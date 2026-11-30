# switch moderno e pattern matching

No módulo Fundamentos, o `switch` comparava um valor com uma lista de constantes, como `case 1` ou `case "pt"`. No módulo de Orientação a Objetos, para usar um método que só uma subclasse tinha, era preciso testar o tipo com `instanceof` e depois fazer um cast.

Esta aula mostra como o Java moderno juntou essas duas ideias. Com o **pattern matching** (correspondência de padrões), o `switch` e o `instanceof` passam a testar o **tipo** e a **forma** de um objeto e, ao mesmo tempo, extrair dele o que você precisa. O resultado é um código mais curto e mais seguro.

## Revisão: `switch` como expressão (Java 14+)

Você já viu que o `switch` com seta pode produzir um valor e que `case 1, 7 ->` junta vários valores. Faltam dois detalhes:

```java
public class TipoDeDia {
    public static void main(String[] args) {
        System.out.println(tipo(1));
        System.out.println(tipo(3));
        System.out.println(tipo(9));
    }

    static String tipo(int dia) {
        return switch (dia) {
            case 1, 7 -> "fim de semana";
            case 2, 3, 4, 5, 6 -> {
                String t = "dia útil";
                yield t;
            }
            default -> "inválido: " + dia;
        };
    }
}
```

Saída esperada:

```text
fim de semana
dia útil
inválido: 9
```

### `yield`: o valor de um bloco

Quando um `case` precisa de várias instruções, você usa um bloco `{ }`. Dentro de um bloco de um `switch` que produz valor, quem devolve o valor é o **`yield`** (render, produzir). Pense nele como o `return` do `switch`.

Um `return` dentro desse bloco não compila, porque `return` encerraria o **método** inteiro, e não só o `switch`. O `javac` acusa `attempt to return out of a switch expression` ("tentativa de retornar de dentro de uma expressão switch").

### Cobrir todos os casos

Um `switch` que produz valor precisa cobrir **todos** os valores possíveis, porque a variável que recebe o resultado precisa de algum valor em qualquer situação. Com `int`, isso exige um `default`; sem ele, o `javac` acusa `the switch expression does not cover all possible input values`.

O `default` também pode lançar uma exceção, quando um valor fora da lista indica um erro: `default -> throw new IllegalArgumentException("dia inválido: " + dia);`.

## Pattern matching no `instanceof` (Java 16+)

Na aula de herança, para usar um método específico de `Cachorro`, eram necessárias duas etapas: testar o tipo e converter.

```java
if (animal instanceof Cachorro) {
    Cachorro c = (Cachorro) animal;
    c.buscarBolinha();
}
```

O nome `Cachorro` aparece três vezes. Com pattern matching, o próprio teste já cria a variável convertida:

```java
if (animal instanceof Cachorro c) {
    c.buscarBolinha();
}
```

Leia `animal instanceof Cachorro c` como: "se `animal` for um `Cachorro`, chame-o de `c`". Se o teste der certo, a variável `c`, do tipo `Cachorro`, já existe dentro do `if`. Se der errado, `c` não existe, e nenhum cast errado é possível.

```java
public class InstanceofModerno {
    public static void main(String[] args) {
        Object[] coisas = {"Java", 42, "oi", 3.5};
        for (Object obj : coisas) {
            if (obj instanceof String s && s.length() > 3) {
                System.out.println("Texto longo: " + s.toUpperCase());
            } else if (obj instanceof Integer n) {
                System.out.println("Inteiro: " + (n + 1));
            } else {
                System.out.println("Outra coisa: " + obj);
            }
        }
    }
}
```

Saída esperada:

```text
Texto longo: JAVA
Inteiro: 43
Outra coisa: oi
Outra coisa: 3.5
```

- `Object[]` guarda objetos de qualquer tipo, porque toda classe estende `Object`. Os números `42` e `3.5` viram `Integer` e `Double` por autoboxing.
- Em `obj instanceof String s && s.length() > 3`, a variável `s` já pode ser usada **depois do `&&`**. Isso funciona por causa do curto-circuito: o lado direito só é avaliado se o teste de tipo der certo, e aí `s` existe.
- `"oi"` é um texto, mas curto: a condição completa dá `false`, e ele cai no `else`.

## Padrões no `switch` (Java 21)

No Java 21, o `switch` aceita **qualquer objeto** e escolhe o `case` pelo **tipo** do objeto. Cada `case` declara um tipo e uma variável, como no `instanceof`:

```java
public class SwitchDeTipos {
    public static void main(String[] args) {
        System.out.println(descrever(5));
        System.out.println(descrever(-2));
        System.out.println(descrever("oi"));
        System.out.println(descrever(3.5));
        System.out.println(descrever(null));
    }

    static String descrever(Object o) {
        return switch (o) {
            case null -> "nulo";
            case Integer i when i > 0 -> "inteiro positivo: " + i;
            case Integer i -> "inteiro: " + i;
            case String s -> "texto com " + s.length() + " letras";
            default -> "outra coisa";
        };
    }
}
```

Saída esperada:

```text
inteiro positivo: 5
inteiro: -2
texto com 2 letras
outra coisa
nulo
```

- `case Integer i ->` vale quando `o` é um `Integer`, e cria a variável `i` já convertida.
- `case Integer i when i > 0 ->` acrescenta uma **guarda** com `when`: o `case` só vale se o tipo combinar **e** a condição for verdadeira. Se a condição for falsa, o `switch` continua tentando os `case` seguintes. Por isso, `-2` não entrou no primeiro `case Integer`, mas entrou no segundo.
- `case null ->` trata o valor `null`. Sem ele, um `switch` sobre `null` lança `NullPointerException`.
- `default` cobre todos os outros tipos, como o `Double` 3.5.

### A ordem dos `case` importa

Os `case` são testados **de cima para baixo**, e vale o primeiro que combinar. Por isso, um `case` mais genérico antes de um mais específico deixaria o específico inalcançável, e o compilador recusa:

```java
public class Dominado {
    public static void main(String[] args) {
        System.out.println(descrever("oi"));
    }

    static String descrever(Object o) {
        return switch (o) {
            case CharSequence cs -> "texto";
            case String s -> "string";
            default -> "outro";
        };
    }
}
```

```text
Dominado.java:9: error: this case label is dominated by a preceding case label
            case String s -> "string";
                 ^
1 error
```

`String` é uma `CharSequence` (uma interface implementada por vários tipos de texto), então o primeiro `case` já pegaria todas as Strings. A mensagem diz: "este `case` é dominado por um `case` anterior". Coloque o `case` mais específico primeiro, como na regra dos `catch`.

## `sealed`: o compilador conhece todos os casos (Java 17+)

Num `switch` sobre `Object`, é preciso um `default` (ou um `case` que aceite qualquer valor, como `case Object o`), porque existem infinitos tipos possíveis. Mas, muitas vezes, você sabe exatamente quais tipos podem aparecer: uma forma geométrica é um círculo ou um quadrado, e mais nada.

Uma interface (ou classe) **`sealed`** (selada) declara, com `permits`, a lista **completa** de quem pode implementá-la. Nenhuma outra classe pode implementá-la. Com isso, o compilador sabe quando um `switch` cobriu todos os casos e dispensa o `default`:

```java
public class Areas {
    public static void main(String[] args) {
        Forma[] formas = { new Circulo(1), new Quadrado(2) };
        for (Forma f : formas) {
            System.out.println(nome(f) + ": " + area(f));
        }
    }

    static String nome(Forma f) {
        return switch (f) {
            case Circulo c -> "círculo";
            case Quadrado q -> "quadrado";
        };
    }

    static double area(Forma f) {
        return switch (f) {
            case Circulo c -> 3.14 * c.raio() * c.raio();
            case Quadrado q -> q.lado() * q.lado();
        };
    }
}

sealed interface Forma permits Circulo, Quadrado {}

record Circulo(double raio) implements Forma {}

record Quadrado(double lado) implements Forma {}
```

Saída esperada:

```text
círculo: 3.14
quadrado: 4.0
```

Os dois `switch` não têm `default`, e mesmo assim compilam: como `Forma` é `sealed` e só permite `Circulo` e `Quadrado`, os dois `case` cobrem todas as formas possíveis.

A grande vantagem aparece quando o programa muda. Se alguém acrescentar `Triangulo` ao `permits` e esquecer de tratá-lo, **todos** os `switch` sem `default` deixam de compilar, apontando exatamente onde falta o caso novo. O erro aparece na compilação, e não com o programa já rodando nas mãos de um usuário.

> [!NOTE]
> Repare que os records, da aula anterior, combinam bem com interfaces `sealed`: os records carregam os dados de cada variante, e a interface `sealed` lista todas as variantes. Records podem implementar interfaces, como você viu. Quem implementa uma interface `sealed` precisa ser `final`, `sealed` ou `non-sealed`. Records já são `final` automaticamente; se você usar classes comuns no lugar deles, declare-as `final class Circulo implements Forma`, senão o `javac` acusa `sealed, non-sealed or final modifiers expected`.

## Padrões de record (Java 21)

Um padrão pode ir além de testar o tipo: ele pode **"abrir" um record** e extrair os componentes direto para variáveis. Isso se chama **padrão de record** (*record pattern*):

```java
public class Onde {
    public static void main(String[] args) {
        System.out.println(onde(new Ponto(0, 0)));
        System.out.println(onde(new Ponto(2, 5)));
        System.out.println(onde("texto"));

        Object o = new Ponto(3, 4);
        if (o instanceof Ponto(int x, int y)) {
            System.out.println("Soma das coordenadas: " + (x + y));
        }
    }

    static String onde(Object o) {
        return switch (o) {
            case Ponto(int x, int y) when x == 0 && y == 0 -> "na origem";
            case Ponto(int x, int y) -> "em (" + x + ", " + y + ")";
            default -> "não é um ponto";
        };
    }
}

record Ponto(int x, int y) {}
```

Saída esperada:

```text
na origem
em (2, 5)
não é um ponto
Soma das coordenadas: 7
```

`case Ponto(int x, int y)` testa se o objeto é um `Ponto` e, ao mesmo tempo, guarda os componentes em `x` e `y`. Sem o padrão de record, seria preciso escrever `case Ponto p` e depois usar `p.x()` e `p.y()`. O mesmo vale no `instanceof`, como mostra o final do `main`.

## Pratique

**1.** Sem executar, diga o que este método devolve para `7`, `-7` e `"7"`:

```java
static String classificar(Object o) {
    return switch (o) {
        case Integer i when i % 2 == 0 -> "par";
        case Integer i -> "ímpar";
        case String s -> "texto";
        default -> "?";
    };
}
```

<details>
<summary>Ver resposta</summary>

`7`: `"ímpar"`. `-7`: `"ímpar"` (`-7 % 2` é `-1`, diferente de 0). `"7"`: `"texto"`, porque é uma `String`, não um `Integer`.

</details>

**2.** Reescreva com pattern matching no `instanceof`:

```java
if (obj instanceof String) {
    String texto = (String) obj;
    System.out.println(texto.length());
}
```

<details>
<summary>Ver resposta</summary>

```java
if (obj instanceof String texto) {
    System.out.println(texto.length());
}
```

</details>

**3.** Crie o programa `Pagamentos.java` com uma interface `sealed interface Pagamento permits Pix, Cartao {}` e dois records: `Pix(double valor)` e `Cartao(double valor, int parcelas)`. Escreva um método `static String descrever(Pagamento p)` com um `switch` **sem `default`** que devolva `"Pix de 50.0"` ou `"Cartão: 3x de 40.0"` (o valor dividido pelas parcelas). No `main`, descreva um Pix de 50 e um cartão de 120 em 3 parcelas:

```text
Pix de 50.0
Cartão: 3x de 40.0
```

<details>
<summary>Ver uma pista</summary>

Use padrões de record: `case Pix(double valor) -> ...` e `case Cartao(double valor, int parcelas) -> ...`. Como a interface é `sealed`, o `default` não é necessário.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Pagamentos {
    public static void main(String[] args) {
        System.out.println(descrever(new Pix(50)));
        System.out.println(descrever(new Cartao(120, 3)));
    }

    static String descrever(Pagamento p) {
        return switch (p) {
            case Pix(double valor) -> "Pix de " + valor;
            case Cartao(double valor, int parcelas) -> "Cartão: " + parcelas + "x de " + valor / parcelas;
        };
    }
}

sealed interface Pagamento permits Pix, Cartao {}

record Pix(double valor) implements Pagamento {}

record Cartao(double valor, int parcelas) implements Pagamento {}
```

Saída esperada:

```text
Pix de 50.0
Cartão: 3x de 40.0
```

</details>

## Resumo

- Num bloco `{ }` de um `switch` que produz valor, o valor é devolvido com `yield`; `return` ali não compila.
- Um `switch` que produz valor precisa cobrir todos os casos: com `int` e `Object`, isso exige `default` (ou, com `Object`, um `case Object o` no fim).
- `obj instanceof String s` (Java 16+) testa o tipo e já cria a variável convertida. Ela pode ser usada depois de um `&&`.
- No Java 21, o `switch` aceita qualquer objeto e escolhe o `case` pelo tipo: `case Integer i ->`. A guarda `when` acrescenta uma condição.
- Os `case` são testados de cima para baixo. Um `case` genérico antes de um específico dá `this case label is dominated by a preceding case label`.
- Sem `case null`, um `switch` sobre `null` lança `NullPointerException`.
- Uma interface `sealed` (Java 17+) lista quem pode implementá-la com `permits`. Um `switch` que cobre todas as variantes dispensa o `default`.
- Padrões de record (Java 21), como `case Ponto(int x, int y)`, extraem os componentes direto para variáveis.
