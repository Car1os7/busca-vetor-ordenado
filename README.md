## Como executar os códigos

Para executar os algoritmos e realizar os testes empíricos, é necessário possuir o Java JDK instalado e configurado na máquina.

1. Baixe os arquivos do projeto.
2. Abra a pasta do projeto no Visual Studio Code (VS Code).
3. No menu superior, selecione Terminal > Novo Terminal.
4. Certifique-se de que o terminal está na pasta que contém os arquivos V0.java até V6.java.
5. Digite os comandos correspondentes à versão que deseja testar, pressionando Enter após cada comando.

*Versão 0:*

- javac V0.java
- java V0

*Versão 1:*

- javac V1.java
- java V1

*Versão 2:*

- javac V2.java
- java V2

*Versão 3:*

- javac V3.java
- java V3

*Versão 4:*

- javac V4.java
- java V4

*Versão 5:*

- javac V5.java
- java V5

*Versão 6:*

- javac V6.java
- java V6

O comando javac é responsável por compilar o código, enquanto o comando java realiza sua execução.

## Funcionamento dos testes empíricos

Cada versão está configurada para executar automaticamente os testes com os seguintes tamanhos de entrada: 10.000, 50.000, 100.000, 500.000 e 1.000.000 de elementos.

São realizadas cinco rodadas de 1.000 buscas para cada tamanho de entrada, considerando a mediana dos tempos médios obtidos.

A medição utiliza o método System.nanoTime(), com aquecimento prévio da JVM. Os resultados são apresentados diretamente no terminal em nanossegundos (ns) e milissegundos (ms).

Não é necessário modificar os códigos para realizar os testes.

Para garantir uma comparação adequada, todas as versões devem ser executadas na mesma máquina, com as mesmas entradas e condições de execução.

Os tempos obtidos podem variar de acordo com o processador, a memória, o sistema operacional e as condições de execução da máquina utilizada.