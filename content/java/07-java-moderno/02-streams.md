# Streams

Muitas tarefas com coleções seguem o mesmo roteiro: percorrer os itens, ficar só com alguns, transformar cada um e juntar o resultado. Com laços, você escreve **como** fazer cada passo: criar a lista de resultado, escrever o `for`, o `if`, o `add`. Com **streams** (Java 8+), você descreve **o que** quer, numa sequência de etapas, e o Java cuida do laço.

## Laço ou stream: o mesmo problema dos dois jeitos

Problema: a partir de uma lista de números, ficar com os maiores que 3, multiplicar cada um por 10 e ordenar o resultado.

```java
import java.util.*;

public class LacoOuStream {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(5, 2, 8, 1, 9);

        List<Integer> comLaco = new ArrayList<>();
        for (int n : numeros) {
            if (n > 3) {
                comLaco.add(n * 10);
            }
        }
        Collections.sort(comLaco);
        System.out.println(comLaco);

        List<Integer> comStream = numeros.stream()
            .filter(n -> n > 3)
            .map(n -> n * 10)
            .sorted()
            .toList();
        System.out.println(comStream);
    }
}
```

Saída esperada:

```text
[50, 80, 90]
[50, 80, 90]
```

As duas versões dão o mesmo resultado. Na versão com stream, cada linha é uma etapa com um nome que diz o que ela faz: **filtrar**, **transformar**, **ordenar**, **gerar a lista**. Lida de cima para baixo, ela descreve o problema quase em português.

## Uma linha de montagem

Pense num stream como uma esteira de fábrica. Os itens entram por uma ponta, passam por estações, e cada estação faz uma coisa com eles. No fim, sai o produto pronto:

```text
numeros.stream()  →  filter(n > 3)  →  map(n * 10)  →  sorted()  →  toList()
 5 2 8 1 9            5 8 9             50 80 90        50 80 90     [50, 80, 90]
```

Todo stream tem três partes:

1. **Origem**: de onde vêm os itens. As mais comuns são `lista.stream()`, `Stream.of(a, b, c)` e `Arrays.stream(array)`.
2. **Operações intermediárias**: as estações da esteira. Cada uma recebe um stream e devolve **outro stream**, por isso elas podem ser encadeadas com `.`.
3. **Uma operação terminal**: o fim da esteira. Ela produz o resultado (uma lista, um número, um texto) e encerra o stream.

Um stream **não altera a coleção de origem**. No exemplo, `numeros` continua `[5, 2, 8, 1, 9]` depois de tudo. O resultado é sempre uma coisa nova.

> [!NOTE]
> `toList()` é do Java 16+. Em versões anteriores, usa-se `.collect(Collectors.toList())`, que você ainda vai encontrar em muitos códigos. A lista devolvida por `toList()` não pode ser alterada, como a de `List.of`.

## Operações intermediárias

| Operação | O que faz | Exemplo |
|---|---|---|
| `filter(condição)` | fica só com os itens em que a condição dá `true` | `filter(n -> n > 3)` |
| `map(transformação)` | transforma cada item | `map(s -> s.toUpperCase())` |
| `sorted()` | ordena pela ordem natural | `sorted()` |
| `sorted(comparador)` | ordena com um `Comparator` | `sorted(Comparator.reverseOrder())` |
| `distinct()` | remove os repetidos | `distinct()` |
| `limit(n)` | fica com os `n` primeiros | `limit(3)` |
| `skip(n)` | pula os `n` primeiros | `skip(1)` |

O `filter` recebe um `Predicate` e o `map` recebe uma `Function`, as interfaces funcionais da aula anterior. Por isso você passa lambdas ou referências de método para eles.

```java
import java.util.*;

public class Intermediarias {
    public static void main(String[] args) {
        List<String> nomes = List.of("ana", "bia", "caio", "ana", "davi", "eva");

        List<String> resultado = nomes.stream()
            .distinct()
            .map(String::toUpperCase)
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .limit(3)
            .toList();

        System.out.println(resultado);
    }
}
```

Saída esperada:

```text
[DAVI, CAIO, BIA]
```

Etapa por etapa:

1. `distinct()`: tira o segundo `ana`, sobram `ana, bia, caio, davi, eva`.
2. `map(String::toUpperCase)`: `ANA, BIA, CAIO, DAVI, EVA`.
3. `sorted(Comparator.reverseOrder())`: ordem inversa, `EVA, DAVI, CAIO, BIA, ANA`.
4. `skip(1)`: pula o primeiro, sobram `DAVI, CAIO, BIA, ANA`.
5. `limit(3)`: fica com os três primeiros, `DAVI, CAIO, BIA`.

## Operações terminais

| Operação | Resultado |
|---|---|
| `toList()` | uma lista com os itens |
| `count()` | quantos itens há (um `long`) |
| `forEach(ação)` | executa a ação em cada item; não devolve nada |
| `anyMatch(cond)` | `true` se **algum** item satisfaz a condição |
| `allMatch(cond)` | `true` se **todos** satisfazem |
| `noneMatch(cond)` | `true` se **nenhum** satisfaz |
| `findFirst()` | o primeiro item, dentro de um `Optional` (próxima aula) |
| `collect(...)` | junta os itens de outras formas, como um texto ou um mapa |

```java
import java.util.*;

public class Terminais {
    public static void main(String[] args) {
        List<Integer> idades = List.of(15, 22, 17, 30, 41);

        System.out.println(idades.stream().filter(i -> i >= 18).count());
        System.out.println(idades.stream().anyMatch(i -> i > 40));
        System.out.println(idades.stream().allMatch(i -> i > 10));
        System.out.println(idades.stream().noneMatch(i -> i < 0));
        idades.stream().filter(i -> i < 18).forEach(i -> System.out.println("Menor: " + i));
    }
}
```

Saída esperada:

```text
3
true
true
true
Menor: 15
Menor: 17
```

## Números: `mapToInt`, `sum` e `average`

Para somar, tirar a média ou achar o maior número, transforme o stream num **`IntStream`**, um stream especial para `int`, com `mapToInt`. Ele tem métodos numéricos prontos: `sum()`, `average()`, `max()` e `min()`.

```java
import java.util.*;

public class Numeros {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(5, 2, 8, 1, 9);

        int soma = numeros.stream().mapToInt(Integer::intValue).sum();
        double media = numeros.stream().mapToInt(n -> n).average().orElse(0);
        int maior = numeros.stream().mapToInt(n -> n).max().orElse(0);

        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);
        System.out.println("Maior: " + maior);

        List<String> palavras = List.of("sol", "abacaxi", "mar");
        int letras = palavras.stream().mapToInt(String::length).sum();
        System.out.println("Letras: " + letras);
    }
}
```

Saída esperada:

```text
Soma: 25
Média: 5.0
Maior: 9
Letras: 13
```

- `mapToInt(Integer::intValue)` e `mapToInt(n -> n)` fazem o mesmo: convertem cada `Integer` em `int`.
- `mapToInt(String::length)` transforma cada palavra no seu tamanho; depois, `sum()` soma os tamanhos.
- Um stream vazio não tem média nem maior valor. Por isso, `average()` e `max()` devolvem uma "caixa" que pode estar vazia (um `OptionalDouble` e um `OptionalInt`), e o `orElse(0)` informa o valor para esse caso. A próxima aula explica essas caixas.

## `collect`: juntar e agrupar

A operação terminal `collect` recebe um **coletor**, que diz como juntar os itens. A classe `Collectors`, de `java.util.stream`, tem os coletores prontos. Dois dos mais úteis:

```java
import java.util.*;
import java.util.stream.Collectors;

public class Coletores {
    public static void main(String[] args) {
        List<String> nomes = List.of("Ana", "Bia", "Caio", "Davi", "Eva");

        String juntos = nomes.stream().collect(Collectors.joining(", "));
        System.out.println(juntos);

        Map<Integer, List<String>> porTamanho = nomes.stream()
            .collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.toList()));
        System.out.println(porTamanho);
    }
}
```

Saída esperada:

```text
Ana, Bia, Caio, Davi, Eva
{3=[Ana, Bia, Eva], 4=[Caio, Davi]}
```

- `Collectors.joining(", ")` junta os textos com o separador **entre** eles, sem sobrar no fim.
- `Collectors.groupingBy(...)` monta um **mapa** de grupos. O primeiro argumento diz como calcular a chave de cada item (aqui, o tamanho do nome), e o valor é a lista dos itens com aquela chave. Os outros dois argumentos pedem um `TreeMap`, para as chaves ficarem ordenadas, e listas como valores. Só com o primeiro argumento, como em `groupingBy(String::length)`, o Java não garante o tipo do mapa nem a ordem das chaves.

## Dois cuidados

### As operações intermediárias são preguiçosas

As operações intermediárias **não fazem nada sozinhas**. Elas só montam a esteira; os itens só começam a passar quando aparece uma operação terminal. O método `peek`, que executa uma ação em cada item à medida que ele passa, deixa isso visível:

```java
import java.util.stream.Stream;

public class Preguica {
    public static void main(String[] args) {
        Stream.of("a", "b", "c")
            .peek(s -> System.out.print(s))
            .filter(s -> !s.equals("b"));
        System.out.println("| sem operação terminal");

        System.out.println(Stream.of("a", "b", "c")
            .peek(s -> System.out.print(s))
            .filter(s -> !s.equals("b"))
            .toList());
    }
}
```

Saída esperada:

```text
| sem operação terminal
abc[a, c]
```

No primeiro stream, nada foi impresso: sem operação terminal, o `peek` nunca rodou. No segundo, o `toList()` fez os itens passarem, e o `peek` imprimiu `abc` antes de a lista `[a, c]` ser mostrada.

> [!IMPORTANT]
> Um stream sem operação terminal não faz nada. Se um stream "não está funcionando", confira se ele termina com `toList()`, `count()`, `forEach(...)` ou outra operação terminal.

### Um stream só pode ser usado uma vez

Depois da operação terminal, o stream está **consumido**, como uma esteira que já foi esvaziada. Usá-lo de novo lança uma exceção:

```java
import java.util.stream.Stream;

public class UsoUnico {
    public static void main(String[] args) {
        Stream<String> letras = Stream.of("a", "b");
        System.out.println(letras.count());
        System.out.println(letras.toList());
    }
}
```

```text
2
Exception in thread "main" java.lang.IllegalStateException: stream has already been operated upon or closed
	at java.base/java.util.stream.AbstractPipeline.evaluateToArrayNode(AbstractPipeline.java:246)
	at java.base/java.util.stream.ReferencePipeline.toArray(ReferencePipeline.java:616)
	at java.base/java.util.stream.ReferencePipeline.toArray(ReferencePipeline.java:622)
	at java.base/java.util.stream.ReferencePipeline.toList(ReferencePipeline.java:627)
	at UsoUnico.main(UsoUnico.java:7)
```

A mensagem diz: "o stream já foi operado ou fechado". As linhas `java.base/...` podem ter outros números na sua versão do Java; a última aponta o seu código. Para percorrer os dados de novo, crie outro stream a partir da origem, com `lista.stream()`. Por isso, é raro guardar um stream numa variável: o normal é criar e consumir numa expressão só.

## Pratique

**1.** Sem executar, diga o que este trecho imprime:

```java
List<String> palavras = List.of("java", "sql", "python", "go", "c");
System.out.println(palavras.stream()
    .filter(p -> p.length() > 2)
    .map(String::length)
    .toList());
```

<details>
<summary>Ver resposta</summary>

```text
[4, 3, 6]
```

O `filter` fica com `java`, `sql` e `python`. O `map` transforma cada palavra no seu tamanho.

</details>

**2.** Qual operação terminal você usaria para responder: (a) "quantos produtos custam mais de 100?"; (b) "existe algum produto sem estoque?"; (c) "monte um texto com todos os nomes separados por vírgula".

<details>
<summary>Ver resposta</summary>

(a) `filter(...)` seguido de `count()`. (b) `anyMatch(...)`. (c) `map(...)` para os nomes, seguido de `collect(Collectors.joining(", "))`.

</details>

**3.** Crie o programa `Notas.java`. A partir de `List<Double> notas = List.of(7.5, 4.0, 9.0, 5.5, 8.0, 3.5);`, use streams para mostrar quantas notas são maiores ou iguais a 6 e a média de todas as notas:

```text
Aprovados: 3
Média: 6.25
```

<details>
<summary>Ver uma pista</summary>

Para contar, use `filter` e `count()`. Para a média de `Double`, use `mapToDouble(n -> n)`, o equivalente de `mapToInt` para números decimais, seguido de `average().orElse(0)`.

</details>

<details>
<summary>Ver solução</summary>

```java
import java.util.*;

public class Notas {
    public static void main(String[] args) {
        List<Double> notas = List.of(7.5, 4.0, 9.0, 5.5, 8.0, 3.5);
        long aprovados = notas.stream().filter(n -> n >= 6).count();
        double media = notas.stream().mapToDouble(n -> n).average().orElse(0);
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Média: " + media);
    }
}
```

Saída esperada:

```text
Aprovados: 3
Média: 6.25
```

`count()` devolve um `long`, por isso a variável `aprovados` tem esse tipo.

</details>

## Resumo

- Um **stream** (Java 8+) processa itens em etapas: **origem** (`lista.stream()`, `Stream.of`, `Arrays.stream`), **operações intermediárias** e **uma operação terminal**.
- O stream não altera a coleção de origem.
- Intermediárias: `filter`, `map`, `sorted`, `distinct`, `limit` e `skip`. Cada uma devolve outro stream.
- Terminais: `toList` (Java 16+), `count`, `forEach`, `anyMatch`, `allMatch`, `noneMatch`, `findFirst` e `collect`.
- `mapToInt` gera um `IntStream`, com `sum()`, `average()`, `max()` e `min()`.
- `Collectors.joining(", ")` junta textos; `Collectors.groupingBy(...)` agrupa num mapa.
- As intermediárias são **preguiçosas**: sem operação terminal, nada acontece.
- Um stream só pode ser usado **uma vez**; depois, lança `IllegalStateException`.
