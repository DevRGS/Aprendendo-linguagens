# try, catch e finally

Na aula anterior, toda exceção derrubava o programa. Mas muitos problemas são previsíveis e têm uma resposta razoável: se o usuário digitou letras onde se esperava um número, o programa pode avisar e pedir de novo, em vez de encerrar. Nesta aula você vai aprender a **tratar** exceções com `try` e `catch` e a garantir que um trecho de código sempre rode com `finally`.

## `try` e `catch`

A ideia é dividir o código em duas partes:

- No bloco **`try`** (tentar), fica o código que pode lançar uma exceção.
- No bloco **`catch`** (capturar), fica o que fazer **se** uma exceção de determinado tipo acontecer.

```text
try {
    // código que pode falhar
} catch (TipoDaExcecao e) {
    // o que fazer se falhar
}
```

```java
public class Conversao {
    public static void main(String[] args) {
        String texto = "12a";
        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Número: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Não é um número: " + e.getMessage());
        }
        System.out.println("O programa continua.");
    }
}
```

Saída esperada:

```text
Não é um número: For input string: "12a"
O programa continua.
```

Acompanhe o que aconteceu:

1. O `try` começa. `Integer.parseInt("12a")` lança uma `NumberFormatException`.
2. O **resto do `try` é pulado**: a linha `"Número: "` nunca roda.
3. A execução salta para o `catch`, porque o tipo da exceção combina com `NumberFormatException`.
4. O `catch` mostra a mensagem.
5. Depois do `catch`, o programa **continua normalmente**. Diferente da aula anterior, nada foi interrompido.

Troque `texto` por `"12"` e execute de novo. Agora o `try` termina sem exceção, o `catch` é **pulado** e a saída é `Número: 12` seguido de `O programa continua.`

### A variável da exceção

Em `catch (NumberFormatException e)`, a variável `e` recebe o próprio objeto da exceção. O nome `e` é uma convenção; você pode escolher outro. Os métodos mais usados são:

| Método | O que devolve | Exemplo com `"12a"` |
|---|---|---|
| `e.getMessage()` | só a mensagem | `For input string: "12a"` |
| `e.toString()` (ou imprimir `e` direto) | o tipo e a mensagem | `java.lang.NumberFormatException: For input string: "12a"` |
| `e.printStackTrace()` | imprime o stack trace completo, sem encerrar o programa | útil para depurar |

## O `catch` pega a exceção e as subclasses dela

Um `catch` captura exceções do tipo indicado **e de todas as subclasses dele**. Lembre da hierarquia: `NumberFormatException` é uma `IllegalArgumentException`, que é uma `RuntimeException`, que é uma `Exception`. Então todos estes `catch` capturariam a exceção do exemplo:

```java
catch (NumberFormatException e)      // o tipo exato
catch (IllegalArgumentException e)   // a superclasse
catch (RuntimeException e)           // mais genérico
catch (Exception e)                  // mais genérico ainda
```

Se o tipo do `catch` não combina com a exceção, ele não a captura, e a exceção continua subindo pela pilha como se não houvesse `try`.

## Vários `catch`

Um mesmo `try` pode ter vários `catch`, um para cada tipo de problema:

```java
public class VariosCatch {
    public static void main(String[] args) {
        processar("12a", 1);
        processar("12", 0);
        processar("12", 4);
    }

    static void processar(String texto, int divisor) {
        try {
            int n = Integer.parseInt(texto);
            System.out.println(n / divisor);
        } catch (NumberFormatException e) {
            System.out.println("Texto inválido");
        } catch (ArithmeticException e) {
            System.out.println("Conta impossível");
        }
    }
}
```

Saída esperada:

```text
Texto inválido
Conta impossível
3
```

O Java testa os `catch` **de cima para baixo** e usa o **primeiro** que combina com a exceção. Os outros são ignorados.

Por isso, a ordem importa: os tipos **mais específicos** vêm **antes** dos mais genéricos. Um `catch (Exception e)` antes de um `catch (ArithmeticException e)` nem compila:

```java
public class OrdemErrada {
    public static void main(String[] args) {
        int zero = 0;
        try {
            System.out.println(10 / zero);
        } catch (Exception e) {
            System.out.println("geral");
        } catch (ArithmeticException e) {
            System.out.println("divisão");
        }
    }
}
```

```text
OrdemErrada.java:8: error: exception ArithmeticException has already been caught
        } catch (ArithmeticException e) {
          ^
1 error
```

A mensagem diz: "a exceção `ArithmeticException` já foi capturada". Como toda `ArithmeticException` é uma `Exception`, o primeiro `catch` já pegaria tudo, e o segundo nunca seria usado. Inverta a ordem para corrigir.

### Multi-catch: vários tipos no mesmo `catch` (Java 7+)

Quando dois tipos de exceção devem ser tratados do mesmo jeito, liste-os no mesmo `catch`, separados por `|`:

```java
public class MultiCatch {
    public static void main(String[] args) {
        String texto = "12";
        int divisor = 0;
        try {
            System.out.println(Integer.parseInt(texto) / divisor);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Entrada inválida: " + e.getMessage());
        }
    }
}
```

Saída esperada:

```text
Entrada inválida: / by zero
```

Os tipos de um multi-catch não podem ser parentes, isto é, um não pode ser subclasse do outro. `NumberFormatException | IllegalArgumentException` não compila, porque o segundo já inclui o primeiro.

## `finally`: executa sempre

O bloco **`finally`**, colocado depois dos `catch`, roda **sempre**: quando o `try` termina normalmente, quando uma exceção é capturada e até quando uma exceção escapa sem ser capturada. O único caso em que ele não roda é o programa ser encerrado à força no meio do caminho, por exemplo com `System.exit`.

```java
public class Finally {
    public static void main(String[] args) {
        int zero = 0;
        try {
            System.out.print("A");
            int x = 10 / zero;
            System.out.print("B");
        } catch (ArithmeticException e) {
            System.out.print("C");
        } finally {
            System.out.print("D");
        }
        System.out.println();
    }
}
```

Saída esperada:

```text
ACD
```

1. O `try` imprime `A`.
2. A divisão lança a exceção, e o resto do `try` (o `B`) é pulado.
3. O `catch` imprime `C`.
4. O `finally` imprime `D`.

Sem a divisão por zero, a saída seria `ABD`: o `catch` não rodaria, mas o `finally`, sim.

O `finally` é o lugar para código de **limpeza**, que precisa rodar aconteça o que acontecer: fechar um arquivo, encerrar uma conexão, liberar um recurso. A última aula deste módulo mostra um jeito ainda melhor de fazer isso.

### `finally` e `return`

O `finally` roda até quando o `try` tem um `return`. O valor do `return` é calculado, o `finally` executa e só então o método termina:

```java
public class FinallyReturn {
    public static void main(String[] args) {
        System.out.println(teste());
    }

    static int teste() {
        try {
            return 1;
        } finally {
            System.out.print("F");
        }
    }
}
```

Saída esperada:

```text
F1
```

O `F` aparece antes do `1`, porque o `finally` roda antes de o valor chegar ao `println` do `main`.

> [!WARNING]
> Não escreva `return` dentro do `finally`. Ele substitui o `return` do `try` e ainda faz desaparecer qualquer exceção que estivesse sendo lançada, escondendo erros.

## Boas práticas

> [!CAUTION]
> Nunca deixe um `catch` vazio, como `catch (Exception e) { }`. Ele "engole" o erro: o programa continua como se nada tivesse acontecido, provavelmente com dados errados, e ninguém fica sabendo. No mínimo, mostre uma mensagem.

- Capture o tipo **mais específico** que você sabe tratar. `catch (Exception e)` captura tudo, inclusive erros de programação que deveriam ser corrigidos no código.
- Coloque no `try` só o trecho que pode falhar, não o método inteiro.
- Trate a exceção onde existe uma resposta útil para ela. Se o método não sabe o que fazer, deixe a exceção subir.

## Pratique

**1.** Sem executar, diga o que este trecho imprime com `texto = "abc"`. E com `texto = "5"`?

```java
try {
    int n = Integer.parseInt(texto);
    System.out.print("X" + n);
} catch (NumberFormatException e) {
    System.out.print("Y");
} finally {
    System.out.print("Z");
}
```

<details>
<summary>Ver resposta</summary>

Com `"abc"`: `YZ`. Com `"5"`: `X5Z`. O `finally` roda nos dois casos.

</details>

**2.** Quais destas ordens de `catch` compilam? (a) `ArithmeticException` e depois `RuntimeException`; (b) `RuntimeException` e depois `ArithmeticException`; (c) `NumberFormatException` e depois `ArithmeticException`.

<details>
<summary>Ver resposta</summary>

(a) e (c) compilam. (b) não compila: `ArithmeticException` é subclasse de `RuntimeException`, então o segundo `catch` nunca seria alcançado. Em (c), os dois tipos não são parentes, e a ordem tanto faz.

</details>

**3.** Crie o programa `Somador.java`. Ele percorre o array `String[] entradas = {"10", "x", "25", "", "5"};`, converte cada item com `Integer.parseInt` e soma os válidos. Para cada item inválido, mostre um aviso e continue:

```text
Ignorado: "x"
Ignorado: ""
Soma: 40
```

<details>
<summary>Ver uma pista</summary>

Coloque o `try`/`catch` **dentro** do `for`, envolvendo só a conversão e a soma. Assim, uma exceção afeta apenas a volta atual do laço. Para mostrar uma aspa dupla dentro de um texto, escreva `\"` (barra invertida e aspa): por exemplo, `"Ignorado: \"" + entrada + "\""`. O módulo Strings explica essas sequências.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Somador {
    public static void main(String[] args) {
        String[] entradas = {"10", "x", "25", "", "5"};
        int soma = 0;
        for (String entrada : entradas) {
            try {
                soma += Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ignorado: \"" + entrada + "\"");
            }
        }
        System.out.println("Soma: " + soma);
    }
}
```

Saída esperada:

```text
Ignorado: "x"
Ignorado: ""
Soma: 40
```

O `\"` dentro do texto produz uma aspa dupla na saída. Sem a barra, a aspa encerraria o texto.

</details>

## Resumo

- Coloque no `try` o código que pode falhar e, no `catch`, o tratamento. Depois do `catch`, o programa continua.
- Quando a exceção acontece, o resto do `try` é pulado. Sem exceção, o `catch` é pulado.
- `e.getMessage()` devolve a mensagem da exceção.
- Um `catch` captura o tipo indicado **e as subclasses** dele. Com vários `catch`, vale o primeiro que combina; ordene do mais específico ao mais genérico.
- Multi-catch (Java 7+): `catch (TipoA | TipoB e)`, com tipos que não sejam parentes.
- O `finally` roda **sempre**, até depois de um `return`. Não use `return` dentro dele.
- Não deixe `catch` vazio.
