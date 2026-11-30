# JDK, JRE e JVM

Quando você for instalar o Java, vai se deparar com três siglas: **JDK**, **JRE** e **JVM**. Elas parecem a mesma coisa, mas cada uma tem um papel. Nesta aula você vai entender o que cada uma faz e por que, para programar, a escolha certa é sempre o JDK.

## Uma está dentro da outra

As três siglas formam camadas, como bonecas russas: a menor fica dentro da média, que fica dentro da maior.

```text
┌─────────────────────────────────────────────┐
│ JDK  (para desenvolver)                     │
│   javac, jshell, jar, javadoc...            │
│  ┌───────────────────────────────────────┐  │
│  │ JRE  (para executar)                  │  │
│  │   bibliotecas padrão                  │  │
│  │  ┌─────────────────────────────────┐  │  │
│  │  │ JVM  (executa o bytecode)       │  │  │
│  │  └─────────────────────────────────┘  │  │
│  └───────────────────────────────────────┘  │
└─────────────────────────────────────────────┘
```

| Sigla | Nome em inglês | Tradução | O que é |
|---|---|---|---|
| **JVM** | Java Virtual Machine | Máquina Virtual Java | O programa que executa o bytecode |
| **JRE** | Java Runtime Environment | Ambiente de Execução Java | JVM + bibliotecas padrão: o necessário para **rodar** programas |
| **JDK** | Java Development Kit | Kit de Desenvolvimento Java | JRE + ferramentas para **criar** programas, como o compilador `javac` |

Uma comparação com música ajuda a fixar:

- A **JVM** é o aparelho de som: ele toca a música (executa o bytecode).
- A **JRE** é o aparelho de som com os cabos e as caixas: tudo o que alguém precisa para **ouvir** música em casa.
- O **JDK** é um estúdio de gravação: tem o aparelho para ouvir e também os equipamentos para **produzir** novas músicas.

Quem só vai usar um programa Java pronto precisa apenas de algo que o execute. Quem vai escrever programas, como você, precisa do estúdio completo.

> [!IMPORTANT]
> Para programar, instale sempre o **JDK**. A JRE não traz o compilador `javac`, então com ela você até roda programas prontos, mas não consegue compilar os seus.

Desde o Java 11, a Oracle deixou de distribuir uma JRE separada para download. Hoje o caminho normal é instalar o JDK, que já inclui tudo o que a JRE tinha.

## O que são as "bibliotecas padrão"

Uma **biblioteca** é um conjunto de código pronto, escrito por outras pessoas, que você pode usar nos seus programas. As bibliotecas padrão do Java vêm junto com a JRE e o JDK e resolvem tarefas comuns: mostrar texto na tela, fazer contas matemáticas, ler arquivos, trabalhar com datas, guardar listas de valores.

Você vai usar a biblioteca padrão desde o primeiro programa. Quando escrever `System.out.println("Olá!")` na próxima aula, estará usando um código que já vem pronto com o Java. Você não precisa saber como ele desenha as letras no terminal; só precisa saber chamá-lo.

## O que a JVM faz por você

A JVM não apenas executa o bytecode. Ela também cuida de tarefas que, em outras linguagens, ficariam por conta de quem programa.

### Executa o bytecode

Cada sistema operacional tem a sua JVM, mas todas entendem o mesmo bytecode. É isso que permite que um `.class` gerado no Windows rode no Linux.

### Gerencia a memória

Enquanto um programa roda, ele guarda dados na **memória RAM** do computador: os números de uma conta, os nomes de uma lista de clientes, o texto digitado pelo usuário. Esses dados ocupam espaço. Quando o programa não precisa mais de um dado, esse espaço deveria ser liberado para outros usos.

Em linguagens como C, quem programa precisa liberar a memória manualmente. Esquecer de liberar faz o programa consumir cada vez mais memória; liberar na hora errada faz o programa travar.

Em Java, a JVM tem um **garbage collector** (coletor de lixo). De tempos em tempos, ele procura dados que nenhuma parte do programa consegue mais alcançar e libera a memória que eles ocupavam. Funciona como uma equipe de limpeza que recolhe o que ninguém está usando. Em Java, esses dados criados pelo programa se chamam **objetos**, e o "caminho" que uma variável guarda até um objeto se chama **referência**. Um objeto sem nenhuma referência apontando para ele não pode mais ser usado, e é esse que o coletor recolhe. Você vai trabalhar com objetos e referências a partir do módulo de Orientação a Objetos. Você não precisa escrever nenhum código para isso.

### Confere o bytecode antes de executar

Antes de rodar um `.class`, a JVM verifica se o bytecode é válido e não tenta fazer operações proibidas, como acessar partes da memória que não pertencem ao programa. Isso traz mais segurança, principalmente quando o código veio de outro lugar.

## As ferramentas do JDK que você vai usar

O JDK traz vários programas que você usa pelo terminal. Nesta trilha, os principais são:

| Ferramenta | Para que serve | Quando aparece |
|---|---|---|
| `javac` | Compila arquivos `.java` em `.class` | A partir do primeiro programa |
| `java` | Executa um programa. Desde o Java 11, também roda direto um programa de um arquivo `.java` só | A partir do primeiro programa |
| `jshell` | Terminal interativo para testar trechos de código, linha por linha (Java 9+) | Na aula de instalação |
| `jar` | Empacota vários `.class` num único arquivo `.jar`, para distribuir o programa | Em projetos maiores |
| `javadoc` | Gera páginas de documentação a partir de comentários especiais no código | Quando você documentar seu código |

## Pratique

**1.** Uma amiga quer apenas usar um programa Java que baixou da internet. Outro amigo quer aprender a programar em Java. O que cada um precisa ter instalado?

<details>
<summary>Ver resposta</summary>

A amiga precisa de algo que **execute** programas Java: uma JVM com as bibliotecas padrão. Hoje isso normalmente vem com o JDK, ou junto com o próprio programa. O amigo precisa do **JDK**, porque só ele traz o compilador `javac`.

</details>

**2.** Verdadeiro ou falso: em Java, é preciso escrever um comando para liberar a memória de cada dado que o programa não usa mais.

<details>
<summary>Ver resposta</summary>

Falso. O garbage collector da JVM encontra os dados que nenhuma parte do programa alcança mais e libera essa memória automaticamente.

</details>

**3.** Qual ferramenta do JDK você usaria para testar rapidamente quanto dá `7 * 6`, sem criar um arquivo?

<details>
<summary>Ver resposta</summary>

O `jshell`. Ele executa cada linha assim que você aperta Enter e mostra o resultado.

</details>

## Resumo

- **JVM:** executa o bytecode, gerencia a memória e confere o código antes de rodar.
- **JRE:** JVM + bibliotecas padrão. Serve para executar programas.
- **JDK:** JRE + ferramentas de desenvolvimento (`javac`, `jshell`, `jar`, `javadoc`). É o que você instala para programar.
- O **garbage collector** libera automaticamente a memória de dados que o programa não usa mais.
- **Bibliotecas** são código pronto. A biblioteca padrão do Java vem com o JDK.
