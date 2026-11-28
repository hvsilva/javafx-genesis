# javafx-genesis
CPU Motorola 68000 em Java, com interface gráfica JavaFX


#1. Objetivos do projeto
Vamos implementar:
Componente	Funcionalidade
CPU68000	Núcleo principal do processador
RegisterBank	Registradores D0–D7 e A0–A7
ProgramCounter	Controle do endereço das instruções
StatusRegister	Flags e estado do processador
ALU	Operações aritméticas e lógicas
MemoryBus	Comunicação entre CPU e memória
RAM	Armazenamento de dados e instruções
InstructionDecoder	Decodificação dos opcodes
InstructionExecutor	Execução das instruções
JavaFX	Interface gráfica e visualização

#2. Arquitetura do Motorola 68000
O Motorola 68000 é um processador com arquitetura de registradores de 32 bits e barramento externo de dados de 16 bits.

Características importantes:
- Registradores de dados de 32 bits.
- Registradores de endereço de 32 bits.
- Barramento de dados de 16 bits.
- Endereçamento de até 24 bits físicos.
- Organização Big Endian.
- Instruções de tamanho variável.
- Modos de endereçamento variados.
