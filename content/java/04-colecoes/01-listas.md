# Listas

Arrays têm um limite importante: o tamanho é definido na criação e nunca muda. Isso funciona quando você sabe exatamente quantos itens terá, como os 12 meses do ano. Mas, num carrinho de compras, numa lista de tarefas ou na lista de presença de uma turma, os itens entram e saem o tempo todo, e você não sabe de antemão quantos serão.

Para esses casos, Java oferece as **coleções**: classes prontas da biblioteca padrão que guardam grupos de objetos e **crescem e diminuem conforme a necessidade**. Este módulo apresenta as três mais usadas: **listas**, **conjuntos** e **mapas**. Começamos pela lista, a mais comum de todas.

## Sua primeira lista

Uma lista guarda itens **em ordem**, cada um numa posição numerada a partir de 0, como um array. A diferença é que você pode acrescentar e remover itens quando quiser.

```java
import java.util.ArrayList;
import java.util.List;

public class Turma {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();
        System.out.println(nomes);

        nomes.add("Ana");
        nomes.add("Bia");
        nomes.add("Caio");

        System.out.println(nomes);
        System.out.println(nomes.size());
        System.out.println(nomes.get(0));
    }
}
```

Saída esperada:

```text
[]
[Ana, Bia, Caio]
3
Ana
```

A lista começa vazia (`[]`). Cada `add` acrescenta um nome no final. `size()` informa quantos itens existem, e `get(0)` devolve o item da posição 0. Repare que, diferente de um array, uma lista pode ser impressa direto com `println`, e o resultado já é legível.

Agora, vamos entender cada parte da criação da lista.

### Os `import`

As coleções ficam no pacote `java.util`, que não é importado automaticamente. Por isso o arquivo começa com:

```java
import java.util.ArrayList;
import java.util.List;
```

Quando você usa várias classes do mesmo pacote, pode importar todas de uma vez com `import java.util.*;`. O `*` significa "todas as classes deste pacote". Os exemplos deste módulo usam essa forma curta.

### `List` e `ArrayList`

```java
List<String> nomes = new ArrayList<>();
```

Você conheceu interfaces no módulo de Orientação a Objetos. Aqui elas aparecem na prática:

- `List` é uma **interface**: o contrato que diz o que toda lista sabe fazer (`add`, `get`, `size`...).
- `ArrayList` é uma **classe que implementa** esse contrato. É a implementação de lista mais usada, e guarda os itens internamente num array que cresce sozinho quando enche.

A variável é declarada com o tipo da interface (`List`), e o objeto é criado com a classe concreta (`ArrayList`). É polimorfismo, como na aula de herança. A vantagem: o resto do código só depende do contrato `List`, e trocar a implementação no futuro exige mudar uma única linha.

### O tipo entre `< >`: genéricos

O `<String>` diz que a lista guarda **apenas** textos. Esse recurso se chama **genéricos** (*generics*): o tipo dos elementos fica entre os sinais de menor e maior. O compilador confere cada uso e impede que um item do tipo errado entre na lista:

```java
import java.util.*;

public class TipoErrado {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();
        nomes.add(42);
    }
}
```

```text
TipoErrado.java:6: error: no suitable method found for add(int)
        nomes.add(42);
             ^
    method List.add(String) is not applicable
      (argument mismatch; int cannot be converted to String)
    method List.add(int,String) is not applicable
      (actual and formal argument lists differ in length)
1 error
```

A primeira linha diz: "nenhum método `add` adequado para um `int`". Em seguida, o compilador lista os métodos `add` que existem e explica por que nenhum serve. O primeiro esperava um `String`, e `int cannot be converted to String` (um `int` não pode ser convertido em `String`). O segundo recebe dois argumentos, a posição e o texto, e você passou só um. Graças a essa verificação, quando você lê um item com `get`, tem a garantia de que é um `String`.

O `<>` vazio do lado direito, chamado de **diamante** (Java 7+), repete o tipo declarado à esquerda. `new ArrayList<>()` é um atalho para `new ArrayList<String>()`.

## Operações comuns

| Método | O que faz |
|---|---|
| `add(x)` | acrescenta `x` no fim |
| `add(i, x)` | insere `x` na posição `i`, empurrando os seguintes uma posição para a frente |
| `get(i)` | devolve o item da posição `i` |
| `set(i, x)` | troca o item da posição `i` por `x` |
| `remove(i)` | remove o item da posição `i` |
| `remove(x)` | remove a primeira ocorrência do valor `x` |
| `size()` | devolve quantos itens há |
| `contains(x)` | devolve `true` se `x` está na lista |
| `indexOf(x)` | devolve a posição da primeira ocorrência de `x`, ou `-1` se não existir |
| `isEmpty()` | devolve `true` se a lista está vazia |
| `clear()` | remove todos os itens |

Veja as operações em sequência, com o estado da lista depois de cada uma:

```java
import java.util.*;

public class Frutas {
    public static void main(String[] args) {
        List<String> frutas = new ArrayList<>();
        frutas.add("maçã");
        frutas.add("uva");
        System.out.println(frutas);

        frutas.add(0, "pera");
        System.out.println(frutas);

        frutas.set(2, "kiwi");
        System.out.println(frutas);

        frutas.remove("maçã");
        System.out.println(frutas);

        System.out.println(frutas.contains("kiwi"));
        System.out.println(frutas.indexOf("uva"));
        System.out.println(frutas.isEmpty());
    }
}
```

Saída esperada:

```text
[maçã, uva]
[pera, maçã, uva]
[pera, maçã, kiwi]
[pera, kiwi]
true
-1
false
```

1. Dois `add` colocam `maçã` e `uva` no fim.
2. `add(0, "pera")` insere `pera` na posição 0. Os outros itens andam uma posição.
3. `set(2, "kiwi")` substitui o item da posição 2 (`uva`) por `kiwi`.
4. `remove("maçã")` procura `maçã` e a remove. `kiwi` passa para a posição 1.
5. `contains("kiwi")` é `true`; `indexOf("uva")` é `-1`, porque a uva já saiu; `isEmpty()` é `false`.

> [!WARNING]
> `get`, `set` e `remove` com uma posição inexistente lançam `IndexOutOfBoundsException`. Numa lista vazia, `get(0)` resulta em `Index 0 out of bounds for length 0`, a mesma ideia do erro de índice dos arrays.

## Listas de números: as classes empacotadoras

Genéricos só aceitam **objetos**, nunca tipos primitivos. Por isso, uma lista de `int` não compila:

```java
import java.util.*;

public class ListaDeInt {
    public static void main(String[] args) {
        List<int> notas = new ArrayList<>();
    }
}
```

```text
ListaDeInt.java:5: error: unexpected type
        List<int> notas = new ArrayList<>();
             ^
  required: reference
  found:    int
1 error
```

A mensagem diz que o compilador esperava uma **referência** (um tipo de objeto) e encontrou `int`. A solução é usar a classe empacotadora que você conheceu na aula de conversões: `Integer` para `int`, `Double` para `double`, `Character` para `char` e `Boolean` para `boolean`. Graças ao autoboxing, você continua trabalhando com números normalmente:

```java
import java.util.*;

public class Notas {
    public static void main(String[] args) {
        List<Integer> notas = new ArrayList<>();
        notas.add(7);
        notas.add(9);
        notas.add(10);

        int primeira = notas.get(0);
        int soma = 0;
        for (int nota : notas) {
            soma += nota;
        }
        System.out.println("Primeira: " + primeira);
        System.out.println("Média: " + (double) soma / notas.size());
    }
}
```

Saída esperada:

```text
Primeira: 7
Média: 8.666666666666666
```

O `int` 7 vira `Integer` automaticamente ao entrar na lista, e volta a ser `int` ao sair. O `for-each` funciona com listas exatamente como com arrays.

### A armadilha do `remove` com números

Uma lista tem dois métodos `remove`: um que recebe uma **posição** (`int`) e outro que recebe um **objeto**. Numa `List<Integer>`, `remove(1)` usa o primeiro, porque `1` é um `int`. (O exemplo cria a lista já com itens usando `List.of`, explicado logo abaixo.)

```java
import java.util.*;

public class RemoverNumero {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>(List.of(10, 20, 1));
        numeros.remove(1);
        System.out.println(numeros);

        numeros.remove(Integer.valueOf(1));
        System.out.println(numeros);
    }
}
```

Saída esperada:

```text
[10, 1]
[10]
```

> [!CAUTION]
> Em `List<Integer>`, `remove(1)` remove o item da **posição** 1 (o 20), e não o número 1. Para remover pelo **valor**, transforme o número em objeto antes: `remove(Integer.valueOf(1))`.

## Listas que não mudam: `List.of` (Java 9+)

Quando você já conhece os itens e eles não vão mudar, `List.of(...)` cria a lista numa linha só:

```java
List<String> cores = List.of("azul", "verde", "roxo");
```

Essa lista é **imutável**: não aceita alterações. `add`, `remove` e `set` compilam, porque existem na interface `List`, mas lançam uma exceção ao executar:

```java
import java.util.*;

public class Imutavel {
    public static void main(String[] args) {
        List<String> cores = List.of("azul", "verde");
        System.out.println(cores);
        cores.add("roxo");
    }
}
```

```text
[azul, verde]
Exception in thread "main" java.lang.UnsupportedOperationException
	at java.base/java.util.ImmutableCollections.uoe(ImmutableCollections.java:142)
	at java.base/java.util.ImmutableCollections$AbstractImmutableCollection.add(ImmutableCollections.java:147)
	at Imutavel.main(Imutavel.java:7)
```

`UnsupportedOperationException` significa "operação não suportada". `List.of` também recusa `null`: `List.of("a", null)` lança `NullPointerException`.

Para uma lista que já começa com itens **e** pode mudar, crie um `ArrayList` a partir de `List.of`, como no exemplo do `remove`: `new ArrayList<>(List.of(10, 20, 1))`. O `ArrayList` copia os itens e pode ser alterado à vontade.

## Array ou lista?

| | Array | `ArrayList` |
|---|---|---|
| Tamanho | fixo | cresce e diminui |
| Tipos primitivos | aceita (`int[]`) | não aceita; use `List<Integer>` |
| Ler um item | `arr[i]` | `lista.get(i)` |
| Tamanho atual | `arr.length` (atributo) | `lista.size()` (método) |
| Imprimir com `println` | mostra algo como `[I@1b6d3586` | mostra os itens, como `[1, 2, 3]` |

No dia a dia, listas são muito mais usadas que arrays. Use arrays quando o tamanho é realmente fixo ou quando você precisa de primitivos por desempenho.

## Pratique

**1.** Sem executar, diga o que este trecho imprime:

```java
List<String> fila = new ArrayList<>();
fila.add("Ana");
fila.add("Bia");
fila.add(1, "Caio");
fila.remove(0);
System.out.println(fila + " " + fila.size());
```

<details>
<summary>Ver resposta</summary>

```text
[Caio, Bia] 2
```

Depois dos dois `add`: `[Ana, Bia]`. O `add(1, "Caio")` insere na posição 1: `[Ana, Caio, Bia]`. O `remove(0)` tira a Ana.

</details>

**2.** O que imprime cada `println`, com `List<Integer> n = new ArrayList<>(List.of(5, 7, 1));`?

```java
n.remove(1);
System.out.println(n);
n.remove(Integer.valueOf(1));
System.out.println(n);
```

<details>
<summary>Ver resposta</summary>

```text
[5, 1]
[5]
```

`remove(1)` remove a posição 1 (o 7). `remove(Integer.valueOf(1))` remove o valor 1.

</details>

**3.** Crie o programa `ListaDeCompras.java`. Comece com uma lista vazia, adicione "arroz", "feijão" e "café", troque "feijão" por "macarrão" usando `set` e `indexOf`, remova "arroz" e mostre a lista final e o total de itens:

```text
[macarrão, café]
Itens: 2
```

<details>
<summary>Ver uma pista</summary>

`indexOf("feijão")` devolve a posição do feijão. Use essa posição no `set`: `compras.set(compras.indexOf("feijão"), "macarrão");`.

</details>

<details>
<summary>Ver solução</summary>

```java
import java.util.*;

public class ListaDeCompras {
    public static void main(String[] args) {
        List<String> compras = new ArrayList<>();
        compras.add("arroz");
        compras.add("feijão");
        compras.add("café");
        compras.set(compras.indexOf("feijão"), "macarrão");
        compras.remove("arroz");
        System.out.println(compras);
        System.out.println("Itens: " + compras.size());
    }
}
```

Saída esperada:

```text
[macarrão, café]
Itens: 2
```

</details>

## Resumo

- Coleções guardam grupos de objetos e crescem conforme a necessidade. Elas ficam em `java.util`.
- `List` é a interface; `ArrayList` é a implementação mais usada: `List<String> nomes = new ArrayList<>();`.
- O tipo entre `< >` (genéricos) define o que a lista aceita. O diamante `<>` repete o tipo da esquerda.
- Principais métodos: `add`, `get`, `set`, `remove`, `size`, `contains`, `indexOf` e `isEmpty`.
- Genéricos não aceitam primitivos: use `List<Integer>`, não `List<int>`.
- Em `List<Integer>`, `remove(1)` remove a **posição** 1; para remover o valor, use `remove(Integer.valueOf(1))`.
- `List.of(...)` cria uma lista **imutável** (Java 9+); alterá-la lança `UnsupportedOperationException`. Para uma cópia alterável, use `new ArrayList<>(List.of(...))`.
