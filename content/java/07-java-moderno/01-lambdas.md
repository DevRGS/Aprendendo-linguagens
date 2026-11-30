# Lambdas e interfaces funcionais

Este módulo apresenta recursos que chegaram ao Java a partir da versão 8 e mudaram bastante a forma de escrever código na linguagem. Cada aula indica a versão em que o recurso apareceu. Todos funcionam no Java 21, a versão desta trilha.

Você já encontrou duas novidades sem uma explicação completa: `nomes.removeIf(n -> n.isEmpty())`, no módulo Coleções, e `Comparator.comparing(Pessoa::getNome)`, na aula de ordenação. A primeira é uma **lambda**; a segunda, uma **referência de método**. Nesta aula você vai entender as duas.

## O problema: passar um comportamento

Imagine um método que filtra uma lista de palavras. Hoje você quer as palavras longas; amanhã, as que começam com "a"; depois, as que terminam com "s". Escrever um método para cada critério seria repetitivo, porque o laço é sempre o mesmo e só a **condição** muda.

O ideal seria passar a condição como argumento, assim como você passa um número ou um texto. Antes do Java 8, isso exigia criar uma classe que implementasse uma interface, só para carregar um pedaço de código. Com o Java 8, você escreve só a condição:

```java
import java.util.*;

public class Filtrar {
    public static void main(String[] args) {
        List<String> palavras = new ArrayList<>(List.of("sol", "abacaxi", "asa", "computador", "mar"));

        List<String> longas = new ArrayList<>(palavras);
        longas.removeIf(p -> p.length() <= 3);
        System.out.println(longas);

        List<String> comA = new ArrayList<>(palavras);
        comA.removeIf(p -> !p.startsWith("a"));
        System.out.println(comA);
    }
}
```

Saída esperada:

```text
[abacaxi, computador]
[abacaxi, asa]
```

O mesmo método, `removeIf`, recebeu duas condições diferentes. Cada condição é uma lambda.

## O que é uma lambda

Uma **lambda** (Java 8+) é uma **função curta e sem nome**, escrita no próprio lugar onde vai ser usada e passada como valor. O formato geral é:

```text
(parâmetros) -> expressão
(parâmetros) -> { instruções }
```

Leia a seta `->` como "produz" ou "faz". Em `p -> p.length() <= 3`, a lambda recebe um parâmetro `p` e produz o resultado de `p.length() <= 3`, um `boolean`.

As formas mais comuns:

| Situação | Exemplo |
|---|---|
| Um parâmetro: os parênteses são opcionais | `x -> x * 2` |
| Vários parâmetros: parênteses obrigatórios | `(a, b) -> a + b` |
| Nenhum parâmetro: parênteses vazios | `() -> System.out.println("Olá!")` |
| Várias instruções: chaves e `return` | `s -> { int t = s.length(); return t > 5; }` |

Na forma com expressão, o resultado da expressão é devolvido automaticamente. Na forma com chaves, você escreve as instruções e, se a lambda devolver algo, usa `return`, como num método comum.

Você não precisa escrever o tipo dos parâmetros: o compilador o descobre pelo contexto. Em `palavras.removeIf(p -> ...)`, ele sabe que `p` é uma `String`, porque a lista é de `String`.

## Interfaces funcionais

Uma lambda não existe solta: ela sempre ocupa o lugar de uma **interface funcional**, que é uma interface com **exatamente um método abstrato**. Métodos `default` e `static` não entram na conta. A lambda vira a implementação desse único método.

Você estudou interfaces no módulo de Orientação a Objetos. Compare duas formas de implementar a mesma interface:

```java
public class Comparacao {
    public static void main(String[] args) {
        Operacao soma = new Soma();
        Operacao multiplicacao = (a, b) -> a * b;

        System.out.println(soma.aplicar(3, 4));
        System.out.println(multiplicacao.aplicar(3, 4));
    }
}

@FunctionalInterface
interface Operacao {
    int aplicar(int a, int b);
}

class Soma implements Operacao {
    @Override
    public int aplicar(int a, int b) {
        return a + b;
    }
}
```

Saída esperada:

```text
7
12
```

A classe `Soma` e a lambda `(a, b) -> a * b` fazem o mesmo papel: implementam o método `aplicar` da interface `Operacao`. A lambda só dispensa a cerimônia de criar uma classe com nome. Quando você chama `multiplicacao.aplicar(3, 4)`, o código da lambda é executado com `a = 3` e `b = 4`.

A anotação `@FunctionalInterface` é opcional, mas pede ao compilador que confira se a interface tem mesmo um único método abstrato. Com dois, ele recusa: `Unexpected @FunctionalInterface annotation`.

### As interfaces funcionais prontas

Na maioria dos casos, você não precisa criar sua própria interface. O pacote `java.util.function` traz as formas mais comuns:

| Interface | Recebe | Devolve | Método | Exemplo |
|---|---|---|---|---|
| `Predicate<T>` | um `T` | `boolean` | `test` | `s -> s.isEmpty()` |
| `Function<T, R>` | um `T` | um `R` | `apply` | `s -> s.length()` |
| `Consumer<T>` | um `T` | nada | `accept` | `s -> System.out.println(s)` |
| `Supplier<T>` | nada | um `T` | `get` | `() -> "valor"` |
| `BiFunction<T, U, R>` | um `T` e um `U` | um `R` | `apply` | `(a, b) -> a + b` |

Os nomes ajudam a lembrar: um *predicate* (predicado) responde sim ou não; uma *function* transforma um valor em outro; um *consumer* consome um valor sem devolver nada; um *supplier* fornece um valor.

```java
import java.util.function.*;

public class Funcionais {
    public static void main(String[] args) {
        Predicate<String> longo = s -> s.length() > 5;
        Function<Integer, Integer> dobro = x -> x * 2;
        Consumer<String> saudar = nome -> System.out.println("Olá, " + nome + "!");
        Supplier<String> padrao = () -> "sem nome";
        BiFunction<Integer, Integer, Integer> soma = (a, b) -> a + b;

        System.out.println(longo.test("Java"));
        System.out.println(dobro.apply(4));
        saudar.accept("Ana");
        System.out.println(padrao.get());
        System.out.println(soma.apply(2, 3));
    }
}
```

Saída esperada:

```text
false
8
Olá, Ana!
sem nome
5
```

Cada variável guarda uma lambda, e cada lambda é executada chamando o método da sua interface: `test`, `apply`, `accept` ou `get`. Interfaces mais antigas também são funcionais e aceitam lambdas, como `Runnable` (método `run`, sem parâmetros e sem retorno) e `Comparator` (método `compare`).

## Referências de método

Quando uma lambda **só chama um método que já existe**, passando adiante o que recebeu, dá para escrever de forma ainda mais curta, com `::`. Isso se chama **referência de método**:

| Lambda | Referência de método | Tipo |
|---|---|---|
| `s -> s.toUpperCase()` | `String::toUpperCase` | método de instância, chamado no próprio parâmetro |
| `x -> System.out.println(x)` | `System.out::println` | método de um objeto específico |
| `s -> Integer.parseInt(s)` | `Integer::parseInt` | método `static` |
| `() -> new ArrayList<>()` | `ArrayList::new` | construtor |

```java
import java.util.*;
import java.util.function.*;

public class Referencias {
    public static void main(String[] args) {
        Function<String, String> maiusculas = String::toUpperCase;
        Function<String, Integer> converter = Integer::parseInt;
        Consumer<String> mostrar = System.out::println;

        mostrar.accept(maiusculas.apply("java"));
        System.out.println(converter.apply("42") + 1);

        List<String> nomes = List.of("Ana", "Bia", "Caio");
        nomes.forEach(System.out::println);
    }
}
```

Saída esperada:

```text
JAVA
43
Ana
Bia
Caio
```

O método `forEach`, que toda lista tem, recebe um `Consumer` e o executa para cada item. `nomes.forEach(System.out::println)` é um jeito curto de imprimir todos os itens, equivalente a `nomes.forEach(n -> System.out.println(n))`.

> [!TIP]
> Use referência de método quando ela deixar o código mais claro. Se a lambda faz mais do que chamar um método, como `s -> s.trim().toUpperCase()`, mantenha a lambda.

## Variáveis de fora da lambda

Uma lambda pode **ler** as variáveis locais do método em que foi escrita, desde que essas variáveis sejam `final` ou **efetivamente finais**, isto é, nunca recebam outro valor depois de criadas:

```java
import java.util.function.*;

public class Captura {
    public static void main(String[] args) {
        int limite = 3;
        Predicate<String> curto = s -> s.length() <= limite;
        System.out.println(curto.test("Ana"));
        System.out.println(curto.test("Carolina"));
    }
}
```

Saída esperada:

```text
true
false
```

A lambda usa `limite`, que nunca muda. Mas uma lambda **não pode alterar** uma variável local de fora, nem usar uma variável que é alterada em outro ponto do método:

```java
import java.util.*;

public class SomaErrada {
    public static void main(String[] args) {
        int total = 0;
        List.of(1, 2, 3).forEach(n -> total += n);
        System.out.println(total);
    }
}
```

```text
SomaErrada.java:6: error: local variables referenced from a lambda expression must be final or effectively final
        List.of(1, 2, 3).forEach(n -> total += n);
                                      ^
1 error
```

A mensagem diz: "variáveis locais usadas numa lambda precisam ser `final` ou efetivamente finais". Essa regra existe porque a lambda pode ser guardada e executada mais tarde, até depois de o método terminar. Para somar valores, use um laço comum ou um stream, assunto da próxima aula: `int total = List.of(1, 2, 3).stream().mapToInt(n -> n).sum();`.

## Pratique

**1.** Qual interface funcional de `java.util.function` combina com cada lambda? (a) `s -> s.isBlank()`; (b) `n -> n * n`; (c) `() -> Math.random()` (`Math.random()` devolve um `double` aleatório, maior ou igual a 0 e menor que 1); (d) `msg -> System.out.println(msg)`.

<details>
<summary>Ver resposta</summary>

(a) `Predicate<String>`, porque devolve `boolean`. (b) `Function<Integer, Integer>`. (c) `Supplier<Double>`, porque não recebe nada. (d) `Consumer<String>`, porque não devolve nada.

</details>

**2.** Reescreva cada lambda como referência de método: (a) `s -> s.length()`; (b) `x -> System.out.println(x)`; (c) `s -> Double.parseDouble(s)`.

<details>
<summary>Ver resposta</summary>

(a) `String::length`; (b) `System.out::println`; (c) `Double::parseDouble`.

</details>

**3.** Crie o programa `Calculadora.java` com um método `static int calcular(int a, int b, BiFunction<Integer, Integer, Integer> operacao)`, que devolve `operacao.apply(a, b)`. No `main`, use-o com lambdas para somar, subtrair e calcular o maior de 8 e 3:

```text
Soma: 11
Subtração: 5
Maior: 8
```

<details>
<summary>Ver uma pista</summary>

Para o maior, a lambda pode chamar `Math.max(a, b)`, ou você pode usar a referência de método `Math::max`. Lembre de `import java.util.function.BiFunction;`.

</details>

<details>
<summary>Ver solução</summary>

```java
import java.util.function.BiFunction;

public class Calculadora {
    public static void main(String[] args) {
        System.out.println("Soma: " + calcular(8, 3, (a, b) -> a + b));
        System.out.println("Subtração: " + calcular(8, 3, (a, b) -> a - b));
        System.out.println("Maior: " + calcular(8, 3, Math::max));
    }

    static int calcular(int a, int b, BiFunction<Integer, Integer, Integer> operacao) {
        return operacao.apply(a, b);
    }
}
```

Saída esperada:

```text
Soma: 11
Subtração: 5
Maior: 8
```

O método `calcular` não sabe qual conta vai fazer: ele recebe o comportamento como argumento. Essa é a ideia central das lambdas.

</details>

## Resumo

- Uma **lambda** (Java 8+) é uma função curta e sem nome: `(parâmetros) -> expressão` ou `(parâmetros) -> { instruções }`.
- Com um parâmetro, os parênteses são opcionais; sem parâmetros, use `()`; com chaves, use `return` para devolver um valor.
- Toda lambda implementa uma **interface funcional**: uma interface com exatamente um método abstrato. `@FunctionalInterface` pede ao compilador que confira.
- Interfaces prontas: `Predicate` (`test`, devolve `boolean`), `Function` (`apply`), `Consumer` (`accept`, não devolve nada), `Supplier` (`get`, não recebe nada) e `BiFunction`.
- **Referências de método** (`String::toUpperCase`, `System.out::println`, `Integer::parseInt`, `ArrayList::new`) são atalhos para lambdas que só chamam um método.
- Lambdas só usam variáveis locais `final` ou efetivamente finais, e não podem alterá-las.
