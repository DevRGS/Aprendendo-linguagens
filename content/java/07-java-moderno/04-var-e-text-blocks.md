# var e text blocks

Esta aula apresenta dois recursos que deixam o código mais curto e legível: o **`var`**, que poupa você de repetir tipos longos, e os **text blocks**, que permitem escrever textos de várias linhas sem uma confusão de `\n` e `+`.

## `var`: o compilador descobre o tipo (Java 10+)

Algumas declarações têm tipos longos. Mesmo com o diamante (`<>`), que você conheceu no módulo Coleções, o tipo completo continua do lado esquerdo:

```java
HashMap<String, List<Integer>> notasPorAluno = new HashMap<>();
```

Com `var`, você escreve o tipo uma vez só, do lado direito, e o compilador **deduz** o tipo da variável a partir do valor inicial:

```java
import java.util.*;

public class Var {
    public static void main(String[] args) {
        var nome = "Ana";
        var idade = 30;
        var altura = 1.68;
        var notas = new ArrayList<Double>();
        var notasPorAluno = new HashMap<String, List<Integer>>();

        notas.add(8.5);
        notasPorAluno.put(nome, List.of(7, 9));

        System.out.println(nome + ", " + idade + ", " + altura);
        System.out.println(notas);
        System.out.println(notasPorAluno);
    }
}
```

Saída esperada:

```text
Ana, 30, 1.68
[8.5]
{Ana=[7, 9]}
```

O compilador deduziu: `nome` é `String`, `idade` é `int`, `altura` é `double`, `notas` é `ArrayList<Double>` e `notasPorAluno` é `HashMap<String, List<Integer>>`. Essa dedução se chama **inferência de tipo**.

### O tipo continua fixo

`var` **não** cria uma variável "sem tipo" ou que aceita qualquer coisa. O tipo é decidido na declaração e continua fixo, exatamente como se você o tivesse escrito. `var` só poupa você de digitá-lo:

```java
public class TipoFixo {
    public static void main(String[] args) {
        var idade = 30;
        idade = "trinta";
    }
}
```

```text
TipoFixo.java:4: error: incompatible types: String cannot be converted to int
        idade = "trinta";
                ^
1 error
```

A variável `idade` é `int`, e um texto não pode ser guardado nela. Java continua estaticamente tipado, com ou sem `var`.

### Onde `var` pode ser usado

- **Só em variáveis locais**, dentro de métodos. Isso inclui o `for` e o `for-each`: `for (var i = 0; i < 3; i++)` e `for (var nome : nomes)`. Atributos de classes e parâmetros de métodos **não** aceitam `var`; num atributo, o `javac` acusa `'var' is not allowed here`.
- A variável precisa de **valor inicial** na mesma linha. `var x;` não compila, porque não há de onde deduzir o tipo.
- O valor inicial não pode ser só `null`. `var x = null;` não compila, porque `null` não diz qual é o tipo. O erro é `cannot infer type for local variable x` ("não é possível inferir o tipo da variável local x").

> [!TIP]
> Use `var` quando o tipo fica **óbvio** pelo lado direito, como em `var lista = new ArrayList<String>();` ou `var nome = "Ana";`. Se quem lê precisar adivinhar o tipo, como em `var resultado = calcular();`, escreva o tipo. O objetivo é deixar o código mais claro, não mais misterioso.

> [!WARNING]
> Com `var`, escreva o tipo dentro do `<>`: `var lista = new ArrayList<String>();`. Se você escrever `var lista = new ArrayList<>();`, não há tipo à esquerda para o diamante copiar, e o Java deduz `ArrayList<Object>`: uma lista que aceita qualquer coisa, como `1` e `"x"` misturados, e perde a verificação dos genéricos.

## Text blocks: textos de várias linhas (Java 15+)

Escrever um texto com várias linhas usando Strings comuns é trabalhoso: é preciso colocar `\n` no fim de cada linha, juntar os pedaços com `+` e escapar cada aspa com `\"`:

```java
String json = "{\n" +
              "  \"nome\": \"Ana\",\n" +
              "  \"idade\": 30\n" +
              "}\n";
```

Um **text block** é um texto delimitado por **três aspas** (`"""`), em que as quebras de linha e as aspas são escritas como aparecem:

```java
public class TextBlock {
    public static void main(String[] args) {
        String json = """
            {
              "nome": "Ana",
              "idade": 30
            }
            """;
        System.out.print(json);
    }
}
```

Saída esperada:

```text
{
  "nome": "Ana",
  "idade": 30
}
```

As duas versões produzem exatamente o mesmo texto, mas o text block é muito mais fácil de ler e de editar.

### As regras do text block

**O texto começa na linha seguinte às aspas de abertura.** Depois do `"""` de abertura, nada mais pode vir na mesma linha; o conteúdo começa na linha de baixo.

**O recuo comum é removido.** O Java olha todas as linhas do conteúdo, incluindo a linha das aspas de fechamento, encontra o menor recuo entre elas e remove esse recuo de todas. O recuo **a mais** de cada linha é mantido:

```text
        String json = """
            {                  ← 12 espaços: o menor recuo
              "nome": "Ana",   ← 14 espaços: sobram 2
              "idade": 30      ← 14 espaços: sobram 2
            }                  ← 12 espaços
            """;               ← 12 espaços (também conta)
```

Por isso, `{` fica sem espaços antes, e as linhas internas ficam com 2. Essa regra permite recuar o text block junto com o resto do código, sem que esse recuo vá parar no texto.

**Aspas comuns não precisam de escape.** Dentro do text block, `"nome"` se escreve como está, sem `\"`.

**Termina com quebra de linha.** Como o `"""` de fechamento está numa linha própria, o texto termina com uma quebra de linha. Por isso o exemplo usa `print`, e não `println`, para não imprimir uma linha em branco a mais. Se você colocar o `"""` de fechamento no fim da última linha de conteúdo, como em `}"""`, o texto termina sem a quebra.

### Text blocks com valores

Para colocar valores dentro de um text block, use `formatted`, com os mesmos marcadores do `String.format`:

```java
public class Modelo {
    public static void main(String[] args) {
        String modelo = """
            Olá, %s!
            Seu pedido nº %d foi enviado.
            """;
        System.out.print(modelo.formatted("Ana", 1234));
    }
}
```

Saída esperada:

```text
Olá, Ana!
Seu pedido nº 1234 foi enviado.
```

Text blocks são úteis para mensagens longas, trechos de HTML, JSON ou SQL, e qualquer texto em que a formatação visual importa.

## Pratique

**1.** Quais destas declarações compilam?

```java
var a = 10;           // (a)
var b;                // (b)
var c = null;         // (c)
var d = List.of(1);   // (d), com import java.util.List
```

<details>
<summary>Ver resposta</summary>

(a) e (d) compilam: `a` é `int` e `d` é `List<Integer>`. (b) não tem valor inicial, e (c) só tem `null`; nos dois casos, o compilador não consegue deduzir o tipo.

</details>

**2.** Qual é a primeira linha do texto guardado em `poema`? Ela tem espaços no começo?

```java
String poema = """
        Batatinha quando nasce
          espalha a rama pelo chão
        """;
```

<details>
<summary>Ver resposta</summary>

A primeira linha é `Batatinha quando nasce`, sem espaços antes. O menor recuo (8 espaços, na primeira linha e na das aspas de fechamento) é removido de todas as linhas. A segunda linha mantém os 2 espaços a mais.

</details>

**3.** Crie o programa `Recibo.java` que use um text block com `formatted` para mostrar um recibo com o nome do cliente (`"Caio"`), o produto (`"Mochila"`) e a quantidade (`2`):

```text
=== RECIBO ===
Cliente: Caio
Produto: Mochila
Quantidade: 2
```

<details>
<summary>Ver uma pista</summary>

Escreva o modelo com `%s` para os textos e `%d` para a quantidade. Use `var` para as variáveis, já que os tipos são óbvios.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Recibo {
    public static void main(String[] args) {
        var cliente = "Caio";
        var produto = "Mochila";
        var quantidade = 2;
        var recibo = """
            === RECIBO ===
            Cliente: %s
            Produto: %s
            Quantidade: %d
            """.formatted(cliente, produto, quantidade);
        System.out.print(recibo);
    }
}
```

Saída esperada:

```text
=== RECIBO ===
Cliente: Caio
Produto: Mochila
Quantidade: 2
```

</details>

## Resumo

- `var` (Java 10+) deixa o compilador deduzir o tipo de uma variável local a partir do valor inicial. O tipo continua **fixo**.
- `var` só vale para variáveis locais com valor inicial, inclusive no `for`. Não vale para atributos, parâmetros, `var x;` nem `var x = null;`.
- Use `var` quando o tipo for óbvio pelo lado direito.
- Um **text block** (Java 15+) é um texto entre `"""`, que começa na linha seguinte à abertura.
- O recuo comum a todas as linhas (incluindo a das aspas de fechamento) é removido; o recuo a mais é mantido.
- Aspas comuns não precisam de escape. Com o `"""` de fechamento numa linha própria, o texto termina com uma quebra de linha.
- `"""...""".formatted(valores)` preenche marcadores como `%s` e `%d`.
