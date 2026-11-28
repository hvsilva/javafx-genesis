package br.com.emulator.ui;

import br.com.emulator.app.EmulatorMachine;
import br.com.emulator.cpu.CPU68000;
import br.com.emulator.cpu.RegisterBank;
import br.com.emulator.cpu.StatusRegister;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MainApp extends Application {
    private final EmulatorMachine machine = new EmulatorMachine();
    private final GridPane registerGrid = new GridPane();
    private final Label pcLabel = new Label();
    private final Label srLabel = new Label();
    private final Label stateLabel = new Label();
    private final Label countLabel = new Label();
    private final Label lastLabel = new Label();
    private final TextArea memoryArea = new TextArea();
    private final ListView<String> history = new ListView<>();
    private final Timeline runner = new Timeline(new KeyFrame(Duration.millis(20), e -> runBatch()));

    @Override
    public void start(Stage stage) {
        stage.setTitle("Motorola 68000 Virtual CPU");
        runner.setCycleCount(Timeline.INDEFINITE);

        Button load = new Button("Load demo");
        Button step = new Button("Step");
        Button run = new Button("Run");
        Button pause = new Button("Pause");
        Button reset = new Button("Reset");

        load.setOnAction(e -> { pause(); machine.loadDemo(); refresh(); });
        step.setOnAction(e -> { pause(); safeStep(); });
        run.setOnAction(e -> { if (!machine.cpu().isStopped()) runner.play(); });
        pause.setOnAction(e -> pause());
        reset.setOnAction(e -> { pause(); machine.loadDemo(); refresh(); });

        ToolBar toolbar = new ToolBar(load, step, run, pause, reset);

        VBox registers = new VBox(8, new Label("DATA REGISTERS"), registerGrid,
                pcLabel, srLabel, stateLabel, countLabel, lastLabel);
        registers.setPadding(new Insets(12));
        registers.setPrefWidth(330);

        memoryArea.setEditable(false);
        memoryArea.setPrefRowCount(14);
        history.setPrefHeight(180);

        VBox right = new VBox(8, new Label("Memory (program area)"), memoryArea,
                new Label("Execution history"), history);
        right.setPadding(new Insets(12));
        VBox.setVgrow(memoryArea, Priority.ALWAYS);

        HBox content = new HBox(12, registers, right);
        HBox.setHgrow(right, Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setTop(toolbar);
        root.setCenter(content);
        root.setPadding(new Insets(10));

        refresh();
        stage.setScene(new Scene(root, 1000, 650));
        stage.show();
    }

    private void runBatch() {
        CPU68000 cpu = machine.cpu();
        try {
            for (int i = 0; i < 100 && !cpu.isStopped(); i++) cpu.step();
        } catch (RuntimeException ex) {
            pause();
            stateLabel.setText("Estado: erro - " + ex.getMessage());
        }
        if (cpu.isStopped()) pause();
        refresh();
    }

    private void safeStep() {
        try { machine.cpu().step(); }
        catch (RuntimeException ex) { stateLabel.setText("Estado: erro - " + ex.getMessage()); }
        refresh();
    }

    private void pause() { runner.pause(); }

    private void refresh() {
        CPU68000 cpu = machine.cpu();
        RegisterBank r = cpu.registers();
        StatusRegister sr = cpu.status();

        registerGrid.getChildren().clear();
        registerGrid.setHgap(16);
        registerGrid.setVgap(7);
        for (int i = 0; i < 8; i++) {
            registerGrid.add(new Label("D" + i), 0, i);
            registerGrid.add(new Label(hex(r.getData(i))), 1, i);
            registerGrid.add(new Label("A" + i), 2, i);
            registerGrid.add(new Label(hex(r.getAddress(i))), 3, i);
        }

        pcLabel.setText("PC: " + hex(r.getPC()));
        srLabel.setText(String.format("SR: %04X   X:%d N:%d Z:%d V:%d C:%d",
                sr.getValue(), bit(sr.isX()), bit(sr.isN()), bit(sr.isZ()),
                bit(sr.isV()), bit(sr.isC())));
        stateLabel.setText("Estado: " + (cpu.isStopped() ? "STOPPED" : "READY"));
        countLabel.setText("Instruções executadas: " + cpu.instructionCount());
        lastLabel.setText("Última: " + cpu.lastInstruction());

        StringBuilder dump = new StringBuilder();
        for (int address = EmulatorMachine.PROGRAM_START;
             address < EmulatorMachine.PROGRAM_START + 24; address += 2) {
            dump.append(String.format("%08X : %04X%n", address,
                    machine.bus().readWord(address)));
        }
        memoryArea.setText(dump.toString());
        history.getItems().setAll(cpu.history());
        if (!history.getItems().isEmpty()) history.scrollTo(history.getItems().size() - 1);
    }

    private int bit(boolean value) { return value ? 1 : 0; }
    private String hex(int value) { return String.format("%08X", value); }

    @Override
    public void stop() { pause(); }

    public static void main(String[] args) { launch(args); }
}
