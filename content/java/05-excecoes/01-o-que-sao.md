# O que são exceções

Ao longo da trilha, você viu dois tipos de erro bem diferentes:

- **Erros de compilação**, como esquecer um `;` ou guardar um texto numa variável `int`. O `javac` os encontra **antes** de o programa rodar, e o programa nem chega a ser executado.
- **Erros durante a execução**, como dividir um inteiro por zero, converter `"abc"` em número ou acessar a posição 5 de um array de tamanho 5. O código compila, mas algo dá errado **enquanto o programa roda**.

Este módulo trata do segundo tipo. Quando algo dá errado durante a execução, o Java **lança uma exceção**: cria um objeto que descreve o problema e interrompe o fluxo normal do programa. Se ninguém **tratar** essa exceção, o programa para e mostra uma mensagem. Nas próximas aulas, você vai aprender a tratar exceções para que o programa reaja ao problema em vez de simplesmente parar.

## Uma exceção na prática

```java
public class Divisao {
    public static void main(String[] args) {
        System.out.println("Começando");
        System.out.println(dividir(10, 0));
        System.out.println("Terminando");
    }

    static int dividir(int a, int b) {
        return a / b;
    }
}
```

```text
Começando
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at Divisao.dividir(Divisao.java:9)
	at Divisao.main(Divisao.java:4)
```

O programa imprimiu `Começando`, chamou `dividir(10, 0)` e, na divisão por zero, foi interrompido. A linha `Terminando` **nunca** foi impressa: quando uma exceção não é tratada, nada do que vem depois é executado.

## Lendo o stack trace

O texto que aparece quando uma exceção não é tratada se chama **stack trace** (rastro da pilha de chamadas). Para entendê-lo, primeiro é preciso entender a pilha.

### A pilha de chamadas

Quando um método chama outro, o Java "empilha" o novo método por cima do anterior, como pratos numa pilha. O método de cima é o que está rodando agora. Quando ele termina, sai da pilha, e o de baixo continua de onde parou.

No exemplo, no momento da divisão, a pilha estava assim:

```text
┌────────────────────────┐
│ dividir  (linha 9)     │  ← rodando agora: a divisão por zero aconteceu aqui
├────────────────────────┤
│ main     (linha 4)     │  ← esperando dividir terminar
└────────────────────────┘
```

O stack trace é uma "fotografia" dessa pilha no momento do erro.

### As partes da mensagem

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at Divisao.dividir(Divisao.java:9)
	at Divisao.main(Divisao.java:4)
```

1. **`Exception in thread "main"`**: aconteceu uma exceção na *thread* principal. Uma thread é uma linha de execução; por enquanto, todos os seus programas têm uma só, chamada `main`.
2. **`java.lang.ArithmeticException`**: o **tipo** da exceção. O nome já sugere o problema: um erro aritmético.
3. **`/ by zero`**: a **mensagem** da exceção, com detalhes ("divisão por zero").
4. **Linhas `at`**: **onde** o problema aconteceu, da chamada mais recente (no topo) para a mais antiga (embaixo). Cada linha mostra a classe, o método, o arquivo e o número da linha. Aqui: a exceção surgiu em `dividir`, na linha 9, que foi chamado por `main`, na linha 4.

> [!TIP]
> Ao ver um stack trace, leia a primeira linha para saber **o quê** aconteceu. Depois, procure a primeira linha `at` que aponta para o **seu** código, e não para classes do Java (as que começam com `java.base/...`). Quase sempre o problema está ali, ou numa linha próxima.

### A exceção sobe pela pilha

Quando uma exceção acontece e o método atual não a trata, ela **sobe** para o método que o chamou. Se esse também não tratar, ela continua subindo. Se chegar ao `main` e passar dele, o programa termina com o stack trace. Esse caminho se chama **propagação**.

Na próxima aula, você vai ver que qualquer método dessa pilha pode "pegar" a exceção no caminho e tratá-la. Aí o programa continua normalmente.

## Uma exceção é um objeto

Uma exceção é um **objeto** de uma classe, como qualquer outro objeto que você já criou. `ArithmeticException` é uma classe da biblioteca padrão, e cada exceção lançada é uma instância dela, que guarda o tipo do erro, a mensagem e o stack trace. Isso permite que o programa examine a exceção e decida o que fazer, como você verá nas próximas aulas.

## A família das exceções

As classes de exceção formam uma hierarquia, ligadas por herança, como as classes do módulo de Orientação a Objetos:

```text
Throwable
├── Error                      problemas graves da JVM
│   ├── OutOfMemoryError
│   └── StackOverflowError
└── Exception
    ├── IOException            e outras exceções "checked"
    └── RuntimeException       exceções "unchecked"
        ├── ArithmeticException
        ├── NullPointerException
        ├── ClassCastException
        ├── IllegalArgumentException
        │   └── NumberFormatException
        └── IndexOutOfBoundsException
            └── ArrayIndexOutOfBoundsException
```

- **`Throwable`** ("que pode ser lançado") é o topo. Só objetos de classes que descendem dele podem ser lançados como exceção.
- **`Error`** representa falhas graves do ambiente, como falta de memória (`OutOfMemoryError`) ou um método que chama a si mesmo sem parar até estourar a pilha (`StackOverflowError`). Em geral, o programa não tenta tratá-las, porque não há muito o que fazer.
- **`Exception`** representa problemas que o programa pode prever e tratar, como um arquivo que não existe (`IOException`).
- **`RuntimeException`**, uma subclasse de `Exception`, costuma indicar **erros de programação**: usar `null`, acessar um índice inválido, dividir por zero. A aula sobre checked e unchecked mostra por que essa divisão importa.

Como é herança, vale a relação "é um": uma `NumberFormatException` **é uma** `IllegalArgumentException`, que **é uma** `RuntimeException`, que **é uma** `Exception`. Isso vai ser importante quando você começar a tratar exceções.

## Exceções que você já encontrou

| Exceção | Quando acontece | Onde você viu |
|---|---|---|
| `ArithmeticException` | divisão **inteira** por zero | Operadores |
| `NumberFormatException` | converter um texto que não é número | Conversões |
| `ArrayIndexOutOfBoundsException` | índice fora dos limites de um array | Arrays |
| `NullPointerException` | usar um atributo ou método por uma referência `null` | Classes e objetos |
| `ClassCastException` | cast para um tipo que o objeto não é | Herança e polimorfismo |
| `UnsupportedOperationException` | alterar uma coleção imutável, como a de `List.of` | Listas |
| `ConcurrentModificationException` | alterar uma coleção durante um `for-each` | Percorrendo coleções |

> [!NOTE]
> Só a divisão **inteira** por zero lança exceção. Com `double`, `10.0 / 0` resulta no valor especial `Infinity`, e o programa continua.

## Pratique

**1.** Este programa compila? O que ele mostra ao executar?

```java
public class Teste {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3};
        System.out.println("A");
        System.out.println(numeros[3]);
        System.out.println("B");
    }
}
```

<details>
<summary>Ver resposta</summary>

Compila, porque o compilador não confere o valor dos índices. Ao executar, mostra:

```text
A
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
	at Teste.main(Teste.java:5)
```

O array só tem as posições 0, 1 e 2. O `B` nunca é impresso.

</details>

**2.** Observe este stack trace. Em que método e em que linha o problema começou? Quem chamou esse método?

```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "<parameter1>" is null
	at Cadastro.validar(Cadastro.java:12)
	at Cadastro.salvar(Cadastro.java:7)
	at Cadastro.main(Cadastro.java:3)
```

<details>
<summary>Ver resposta</summary>

O problema aconteceu no método `validar`, na linha 12 de `Cadastro.java`, ao chamar `length()` num texto que era `null`. `validar` foi chamado por `salvar` (linha 7), que foi chamado por `main` (linha 3).

O `<parameter1>` é como o Java se refere ao primeiro parâmetro do método quando o código foi compilado sem os nomes das variáveis, que é o padrão do `javac`. Compilando com `javac -g`, a mensagem mostra o nome real do parâmetro.

</details>

**3.** Pela hierarquia, responda: (a) `NumberFormatException` é uma `RuntimeException`? (b) `IOException` é uma `RuntimeException`? (c) `StackOverflowError` é uma `Exception`?

<details>
<summary>Ver resposta</summary>

(a) Sim: ela estende `IllegalArgumentException`, que estende `RuntimeException`. (b) Não: ela estende `Exception` diretamente, sem passar por `RuntimeException`. (c) Não: ela é um `Error`. `Error` e `Exception` são "irmãs", ambas filhas de `Throwable`.

</details>

## Resumo

- Uma **exceção** é um objeto que sinaliza um problema **durante a execução**. Se ninguém a tratar, o programa para e mostra o stack trace.
- O **stack trace** mostra o tipo da exceção, a mensagem e, nas linhas `at`, o caminho até o erro, da chamada mais recente para a mais antiga.
- Uma exceção não tratada **sobe pela pilha de chamadas** até alguém tratá-la ou o programa terminar.
- A hierarquia começa em `Throwable`. Abaixo dele estão `Error` (falhas graves da JVM) e `Exception`. `RuntimeException` é uma subclasse de `Exception`.
- Só a divisão **inteira** por zero lança `ArithmeticException`; com `double`, o resultado é `Infinity`.
