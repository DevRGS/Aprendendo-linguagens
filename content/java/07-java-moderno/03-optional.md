# Optional

Muitos métodos podem não ter o que devolver. Buscar um cliente pelo e-mail, quando ninguém tem aquele e-mail. Pegar o primeiro item de uma lista vazia. Encontrar o maior número de um stream sem números.

Por muito tempo, a resposta comum foi devolver `null`. O problema é que nada no código avisa quem chama que o resultado pode ser `null`. Basta esquecer de conferir uma vez para o programa parar com `NullPointerException`, o erro mais comum do Java.

O **`Optional`** (Java 8+) resolve isso deixando a ausência **explícita no tipo**. Pense nele como uma caixa: ela pode conter um valor ou estar vazia. Um método que devolve `Optional<String>` avisa, já na assinatura, "talvez eu não tenha um texto para você", e incentiva quem chama a abrir a caixa com cuidado.

## Devolvendo um `Optional`

```java
import java.util.Optional;

public class Busca {
    public static void main(String[] args) {
        Optional<String> email = buscarEmail("Ana");
        Optional<String> nada = buscarEmail("Zé");

        System.out.println(email);
        System.out.println(nada);
    }

    static Optional<String> buscarEmail(String nome) {
        if ("Ana".equals(nome)) {
            return Optional.of("ana@exemplo.com");
        }
        return Optional.empty();
    }
}
```

Saída esperada:

```text
Optional[ana@exemplo.com]
Optional.empty
```

O método `buscarEmail` devolve um `Optional<String>`: uma caixa que pode ter uma `String`. Quando encontra o e-mail, devolve a caixa com o valor (`Optional.of(...)`); quando não encontra, devolve a caixa vazia (`Optional.empty()`). Em nenhum caso devolve `null`.

## Criando um `Optional`

| Forma | Quando usar |
|---|---|
| `Optional.of(valor)` | quando o valor **com certeza** não é `null`. Se for, lança `NullPointerException` na hora. |
| `Optional.ofNullable(valor)` | quando o valor **pode** ser `null`. Se for, o `Optional` fica vazio. |
| `Optional.empty()` | quando não há valor. |

`Optional.ofNullable` é útil para "embrulhar" resultados de métodos antigos que devolvem `null`, como o `get` dos mapas:

```java
import java.util.*;

public class Embrulhar {
    public static void main(String[] args) {
        Map<String, String> apelidos = Map.of("Ana", "Aninha");

        Optional<String> a = Optional.ofNullable(apelidos.get("Ana"));
        Optional<String> b = Optional.ofNullable(apelidos.get("Caio"));

        System.out.println(a);
        System.out.println(b);
    }
}
```

Saída esperada:

```text
Optional[Aninha]
Optional.empty
```

`apelidos.get("Caio")` devolve `null`, porque a chave não existe. Com `ofNullable`, esse `null` vira um `Optional` vazio. Se você usasse `Optional.of(apelidos.get("Caio"))`, o programa pararia com `NullPointerException`.

## Abrindo a caixa com segurança

O objetivo do `Optional` é que você **sempre diga o que fazer quando ele estiver vazio**. Os métodos principais:

| Método | O que faz |
|---|---|
| `isPresent()` | `true` se há valor |
| `isEmpty()` (Java 11+) | `true` se está vazio |
| `orElse(padrao)` | devolve o valor ou, se estiver vazio, o padrão |
| `orElseThrow()` (Java 10+) | devolve o valor ou, se estiver vazio, lança `NoSuchElementException` |
| `ifPresent(ação)` | executa a ação só se houver valor |
| `map(transformação)` | transforma o valor, se houver; vazio continua vazio |

```java
import java.util.Optional;

public class Usando {
    public static void main(String[] args) {
        Optional<String> email = buscarEmail("Ana");
        Optional<String> nada = buscarEmail("Zé");

        System.out.println(email.isPresent());
        System.out.println(nada.isEmpty());

        System.out.println(email.orElse("sem e-mail"));
        System.out.println(nada.orElse("sem e-mail"));

        System.out.println(email.map(String::toUpperCase).orElse("?"));
        System.out.println(nada.map(String::toUpperCase).orElse("?"));

        email.ifPresent(e -> System.out.println("Enviando para " + e));
        nada.ifPresent(e -> System.out.println("Enviando para " + e));
    }

    static Optional<String> buscarEmail(String nome) {
        if ("Ana".equals(nome)) {
            return Optional.of("ana@exemplo.com");
        }
        return Optional.empty();
    }
}
```

Saída esperada:

```text
true
true
ana@exemplo.com
sem e-mail
ANA@EXEMPLO.COM
?
Enviando para ana@exemplo.com
```

Repare em três comportamentos:

- `orElse` é a forma mais simples de sair do `Optional`: o valor, ou um padrão.
- `map` transforma o conteúdo sem precisar abrir a caixa. Se a caixa estiver vazia, o `map` não faz nada, e o `orElse` seguinte fornece o padrão.
- `ifPresent` só executa a ação quando há valor. Por isso, a última linha do programa não imprimiu nada.

> [!WARNING]
> O `Optional` também tem o método `get()`, que devolve o valor. Mas, se a caixa estiver vazia, ele lança `NoSuchElementException: No value present`, e você volta ao problema do `null`, só que com outra exceção. Prefira `orElse`, `orElseThrow` ou `ifPresent`, que deixam claro o que acontece no caso vazio.

## `orElseThrow`: quando a ausência é um erro

Às vezes, a falta de valor indica um problema que deve interromper a operação. `orElseThrow()` devolve o valor ou lança uma exceção. Você também pode escolher a exceção, passando uma lambda que a cria:

```java
import java.util.Optional;

public class Obrigatorio {
    public static void main(String[] args) {
        try {
            String email = buscarEmail("Zé")
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));
            System.out.println(email);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    static Optional<String> buscarEmail(String nome) {
        if ("Ana".equals(nome)) {
            return Optional.of("ana@exemplo.com");
        }
        return Optional.empty();
    }
}
```

Saída esperada:

```text
Erro: Cliente não encontrado
```

A lambda `() -> new IllegalArgumentException(...)` é um `Supplier`: não recebe nada e fornece a exceção, que só é criada se o `Optional` estiver vazio.

## `Optional` nos streams

Algumas operações terminais de streams devolvem `Optional`, porque o stream pode não ter nenhum item que sirva. É o caso de `findFirst()`, `max(...)` e `min(...)`:

```java
import java.util.*;

public class StreamsComOptional {
    public static void main(String[] args) {
        List<String> nomes = List.of("Ana", "Bia", "Caio");

        String comC = nomes.stream()
            .filter(n -> n.startsWith("C"))
            .findFirst()
            .orElse("ninguém");
        String comZ = nomes.stream()
            .filter(n -> n.startsWith("Z"))
            .findFirst()
            .orElse("ninguém");

        System.out.println(comC);
        System.out.println(comZ);
    }
}
```

Saída esperada:

```text
Caio
ninguém
```

## Quando usar `Optional`

> [!TIP]
> Use `Optional` como **tipo de retorno** de métodos que podem não ter resultado. Evite usá-lo em atributos de classes e em parâmetros de métodos: ali ele costuma complicar mais do que ajudar. E nunca devolva `null` num método cujo tipo de retorno é `Optional`; para "nenhum valor", devolva `Optional.empty()`.

## Pratique

**1.** Sem executar, diga o que cada linha imprime:

```java
Optional<String> a = Optional.of("java");
Optional<String> b = Optional.empty();
System.out.println(a.map(String::length).orElse(0));
System.out.println(b.map(String::length).orElse(0));
System.out.println(b.isPresent());
```

<details>
<summary>Ver resposta</summary>

```text
4
0
false
```

</details>

**2.** O que acontece em cada caso? (a) `Optional.of(null)`; (b) `Optional.ofNullable(null)`; (c) `Optional.empty().get()`.

<details>
<summary>Ver resposta</summary>

(a) Lança `NullPointerException`. (b) Cria um `Optional` vazio. (c) Lança `NoSuchElementException: No value present`.

</details>

**3.** Crie o programa `Estoque.java` com um método `static Optional<Integer> quantidade(String produto)`, que devolve a quantidade de um mapa `Map.of("caneta", 10, "caderno", 0)` ou um `Optional` vazio se o produto não existir. No `main`, mostre a quantidade de "caneta" e de "borracha", usando 0 para produtos inexistentes:

```text
caneta: 10
borracha: 0
```

<details>
<summary>Ver uma pista</summary>

Dentro do método, use `Optional.ofNullable(estoque.get(produto))`. No `main`, chame `quantidade(...).orElse(0)`.

</details>

<details>
<summary>Ver solução</summary>

```java
import java.util.*;

public class Estoque {
    static final Map<String, Integer> ESTOQUE = Map.of("caneta", 10, "caderno", 0);

    public static void main(String[] args) {
        System.out.println("caneta: " + quantidade("caneta").orElse(0));
        System.out.println("borracha: " + quantidade("borracha").orElse(0));
    }

    static Optional<Integer> quantidade(String produto) {
        return Optional.ofNullable(ESTOQUE.get(produto));
    }
}
```

Saída esperada:

```text
caneta: 10
borracha: 0
```

Repare que "caderno" existe com quantidade 0, enquanto "borracha" não existe. Para diferenciar os dois casos, quem chama pode usar `isPresent()` antes do `orElse`.

</details>

## Resumo

- `Optional<T>` (Java 8+) é uma caixa que pode ter um valor do tipo `T` ou estar vazia. Ele torna a ausência de valor explícita no tipo.
- Crie com `Optional.of(valor)` (nunca `null`), `Optional.ofNullable(valor)` (talvez `null`) ou `Optional.empty()`.
- Abra com segurança: `orElse(padrao)`, `orElseThrow()`, `ifPresent(ação)` e `map(transformação)`. Confira com `isPresent()` e `isEmpty()`.
- Evite `get()`: com a caixa vazia, ele lança `NoSuchElementException`.
- `findFirst()`, `max` e `min` dos streams devolvem `Optional`.
- Use `Optional` como retorno de métodos, não em atributos nem parâmetros.
