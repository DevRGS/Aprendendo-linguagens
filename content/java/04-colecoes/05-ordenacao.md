# Ordenação

Colocar itens em ordem é uma das tarefas mais comuns em programas: produtos do mais barato ao mais caro, alunos em ordem alfabética, tarefas da mais urgente à menos urgente. Nesta aula você vai aprender a ordenar listas pela **ordem natural** dos itens, a definir **outras ordens** com um `Comparator` e a dar uma ordem natural às **suas próprias classes** com `Comparable`.

## Ordem natural com `Collections.sort`

A classe `Collections` (com **s** no final), do pacote `java.util`, tem métodos utilitários para coleções. O mais usado é `Collections.sort(lista)`, que ordena a lista pela **ordem natural** dos itens:

```java
import java.util.*;

public class OrdemNatural {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>(List.of(5, 2, 9, 1));
        Collections.sort(numeros);
        System.out.println(numeros);

        List<String> frutas = new ArrayList<>(List.of("uva", "banana", "maçã"));
        Collections.sort(frutas);
        System.out.println(frutas);
    }
}
```

Saída esperada:

```text
[1, 2, 5, 9]
[banana, maçã, uva]
```

A ordem natural dos números é crescente. A dos textos compara os **códigos Unicode** dos caracteres, como você viu na aula de conjuntos. Ela coincide com a ordem alfabética só em palavras sem acento escritas todas em minúsculas (ou todas em maiúsculas).

Para arrays, o equivalente é `Arrays.sort(array)`, que você conheceu no módulo Fundamentos.

> [!NOTE]
> `Collections.sort` altera **a própria lista**; ele não cria uma lista nova. Por isso, com uma lista imutável, como a de `List.of`, ele lança `UnsupportedOperationException`. Copie antes para um `ArrayList`, como nos exemplos acima.

### Ordem alfabética do português

Com nomes que misturam maiúsculas, minúsculas e acentos, a ordem natural fica estranha: `"Érica"` iria para o fim, depois de `"zebra"`. Para a ordem alfabética do português, use um `Collator`, do pacote `java.text`, configurado para o idioma:

```java
import java.text.Collator;
import java.util.*;

public class OrdemAlfabetica {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("ética", "faca", "zebra", "Érica", "Ana", "bruno"));

        Collections.sort(nomes);
        System.out.println(nomes);

        nomes.sort(Collator.getInstance(Locale.forLanguageTag("pt-BR")));
        System.out.println(nomes);
    }
}
```

Saída esperada:

```text
[Ana, bruno, faca, zebra, Érica, ética]
[Ana, bruno, Érica, ética, faca, zebra]
```

- A primeira linha mostra a ordem natural: maiúsculas sem acento primeiro (`Ana`), depois minúsculas sem acento (`bruno`, `faca`, `zebra`) e, por último, as palavras que começam com letra acentuada (`Érica`, `ética`).
- `Locale.forLanguageTag("pt-BR")` representa o português do Brasil, e `Collator.getInstance(...)` cria um comparador que segue as regras alfabéticas desse idioma.
- `nomes.sort(comparador)` é um método da própria lista, que ordena segundo o comparador recebido.

## Uma ordem que você escolhe: `Comparator`

E se você quiser ordenar objetos de uma classe sua, como uma `Pessoa` com nome e idade? Não existe uma ordem natural para pessoas: por nome? por idade? Por isso, se `pessoas` for uma `List<Pessoa>`, a linha `Collections.sort(pessoas)` nem compila. O `javac` acusa `no suitable method found for sort(List<Pessoa>)`, porque esse método só aceita listas de itens que têm ordem natural.

Você informa como comparar com um **`Comparator`**: um objeto que sabe dizer, dados dois itens, qual vem primeiro. O jeito mais simples de criar um é com os métodos prontos da interface `Comparator`:

```java
import java.util.*;

public class OrdenarPessoas {
    public static void main(String[] args) {
        List<Pessoa> pessoas = new ArrayList<>(List.of(
            new Pessoa("Caio", 30),
            new Pessoa("Ana", 25),
            new Pessoa("Bia", 30)
        ));

        pessoas.sort(Comparator.comparingInt(p -> p.getIdade()));
        System.out.println(pessoas);

        pessoas.sort(Comparator.comparing(Pessoa::getNome));
        System.out.println(pessoas);

        pessoas.sort(Comparator.comparingInt(Pessoa::getIdade).reversed());
        System.out.println(pessoas);

        pessoas.sort(Comparator.comparingInt(Pessoa::getIdade).thenComparing(Pessoa::getNome));
        System.out.println(pessoas);
    }
}

class Pessoa {
    private String nome;
    private int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    String getNome() {
        return nome;
    }

    int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return nome + " (" + idade + ")";
    }
}
```

Saída esperada:

```text
[Ana (25), Caio (30), Bia (30)]
[Ana (25), Bia (30), Caio (30)]
[Bia (30), Caio (30), Ana (25)]
[Ana (25), Bia (30), Caio (30)]
```

Vamos por partes.

### `Comparator.comparingInt` e `Comparator.comparing`

`Comparator.comparingInt(p -> p.getIdade())` cria um comparador que, para comparar duas pessoas, extrai a idade de cada uma e compara as idades. O argumento é uma lambda, como a que você viu no `removeIf`: "para cada pessoa `p`, use `p.getIdade()`". O resultado é a primeira linha: da menor idade para a maior.

`Comparator.comparing(...)` faz o mesmo para valores que já têm ordem natural, como textos. A segunda linha ordena pelo nome.

`comparingInt` existe para valores `int` e compara sem convertê-los em `Integer`. Também existem `comparingLong` e `comparingDouble`.

### Referência de método: `Pessoa::getNome`

`Pessoa::getNome` é uma **referência de método**, um atalho para a lambda `p -> p.getNome()`. Leia como "use o método `getNome` de cada pessoa". As duas formas fazem a mesma coisa, com uma exceção mostrada no aviso abaixo; a referência de método é mais curta quando a lambda só chama um método. O módulo Java Moderno explica esse recurso em detalhes.

> [!WARNING]
> Ao encadear `.reversed()` ou `.thenComparing(...)`, o Java não consegue descobrir o tipo de `p` numa lambda como `p -> p.getIdade()` e o trata como `Object`. A linha `pessoas.sort(Comparator.comparingInt(p -> p.getIdade()).reversed());` não compila: o `javac` acusa `cannot find symbol`, com `variable p of type Object`. Nesses casos, use a referência de método (`Pessoa::getIdade`) ou escreva o tipo do parâmetro: `comparingInt((Pessoa p) -> p.getIdade()).reversed()`.

### `reversed` e `thenComparing`

- `.reversed()` inverte a ordem do comparador. Na terceira linha, as pessoas aparecem da maior idade para a menor.
- `.thenComparing(...)` define um **critério de desempate**: quando duas pessoas têm a mesma idade, são ordenadas pelo nome. Na quarta linha, Bia e Caio têm 30 anos, e o nome decide.

### Ordenação estável

Repare na primeira linha: Caio e Bia têm a mesma idade, e Caio aparece antes de Bia. Por quê? Porque era assim na lista original. A ordenação de listas em Java é **estável**: itens empatados mantêm a ordem em que já estavam.

O mesmo acontece na terceira linha. Antes dela, a lista estava ordenada por nome (Bia antes de Caio). Ao ordenar só pela idade invertida, os dois empatam, e Bia continua antes de Caio.

## Ordem natural para a sua classe: `Comparable`

Se a sua classe tem uma ordem "óbvia", que vale na maior parte das situações, ela pode definir essa ordem natural por conta própria. Para isso, implemente a interface `Comparable` e escreva o método `compareTo`:

```java
import java.util.*;

public class OrdenarProdutos {
    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>(List.of(
            new Produto("caderno", 20.0),
            new Produto("caneta", 3.5),
            new Produto("mochila", 120.0)
        ));
        Collections.sort(produtos);
        System.out.println(produtos);
    }
}

class Produto implements Comparable<Produto> {
    private String nome;
    private double preco;

    Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public int compareTo(Produto outro) {
        return Double.compare(this.preco, outro.preco);
    }

    @Override
    public String toString() {
        return nome;
    }
}
```

Saída esperada:

```text
[caneta, caderno, mochila]
```

O `<Produto>` em `Comparable<Produto>` é um genérico, como em `List<String>`: ele diz com que tipo de objeto a classe se compara. Por isso, o parâmetro de `compareTo` é um `Produto`.

O método `compareTo` compara o objeto atual (`this`) com outro e devolve um número que indica a ordem:

| Retorno de `this.compareTo(outro)` | Significado |
|---|---|
| negativo | `this` vem **antes** de `outro` |
| zero | os dois empatam |
| positivo | `this` vem **depois** de `outro` |

Calcular esse número na mão é fácil de errar. `Double.compare(a, b)` e `Integer.compare(a, b)` já devolvem negativo, zero ou positivo, na ordem crescente. Por isso o `compareTo` acima ordena do produto mais barato para o mais caro.

Com `Comparable` implementado, `Collections.sort(produtos)` passa a compilar e usa essa ordem. Você ainda pode ordenar de outros jeitos quando precisar, passando um `Comparator` para o `sort`.

### `Comparable` ou `Comparator`?

| | `Comparable` | `Comparator` |
|---|---|---|
| Onde fica | dentro da própria classe (`compareTo`) | fora da classe, passado para o `sort` |
| Quantas ordens | uma: a ordem natural | quantas você quiser |
| Exemplo | produtos pelo preço | pessoas por nome, por idade, por idade e nome |

`String`, `Integer` e as outras classes da biblioteca implementam `Comparable`. É isso que define a ordem natural delas.

## Pratique

**1.** Sem executar, diga o que este trecho imprime. `Comparator.reverseOrder()` devolve um comparador com a ordem natural invertida, do maior para o menor.

```java
List<Integer> n = new ArrayList<>(List.of(8, 3, 5));
Collections.sort(n);
n.sort(Comparator.reverseOrder());
System.out.println(n);
```

<details>
<summary>Ver resposta</summary>

```text
[8, 5, 3]
```

`Collections.sort` deixa `[3, 5, 8]`, e `Comparator.reverseOrder()` inverte a ordem natural.

</details>

**2.** Com a classe `Pessoa` desta aula, escreva a linha que ordena a lista `pessoas` da maior idade para a menor.

<details>
<summary>Ver resposta</summary>

```java
pessoas.sort(Comparator.comparingInt(Pessoa::getIdade).reversed());
```

</details>

**3.** Crie o programa `Ranking.java` com uma classe `Jogador` que tenha `nome` e `pontos` (`int`), getters e um `toString` que devolve `nome + ": " + pontos`. Ordene a lista abaixo da maior pontuação para a menor e, em caso de empate, pelo nome:

```java
List<Jogador> jogadores = new ArrayList<>(List.of(
    new Jogador("Caio", 80),
    new Jogador("Ana", 95),
    new Jogador("Bia", 80)
));
```

A saída deve ser:

```text
[Ana: 95, Bia: 80, Caio: 80]
```

<details>
<summary>Ver uma pista</summary>

Comece com `Comparator.comparingInt(Jogador::getPontos).reversed()` e desempate com `.thenComparing(Jogador::getNome)`.

</details>

<details>
<summary>Ver solução</summary>

```java
import java.util.*;

public class Ranking {
    public static void main(String[] args) {
        List<Jogador> jogadores = new ArrayList<>(List.of(
            new Jogador("Caio", 80),
            new Jogador("Ana", 95),
            new Jogador("Bia", 80)
        ));
        jogadores.sort(Comparator.comparingInt(Jogador::getPontos).reversed()
            .thenComparing(Jogador::getNome));
        System.out.println(jogadores);
    }
}

class Jogador {
    private String nome;
    private int pontos;

    Jogador(String nome, int pontos) {
        this.nome = nome;
        this.pontos = pontos;
    }

    String getNome() {
        return nome;
    }

    int getPontos() {
        return pontos;
    }

    @Override
    public String toString() {
        return nome + ": " + pontos;
    }
}
```

Saída esperada:

```text
[Ana: 95, Bia: 80, Caio: 80]
```

O `reversed()` vale só para a pontuação, porque foi aplicado antes do `thenComparing`. O desempate pelo nome continua em ordem crescente.

</details>

## Resumo

- `Collections.sort(lista)` ordena a própria lista pela ordem natural. Listas imutáveis lançam `UnsupportedOperationException`.
- A ordem natural de textos segue os códigos Unicode. Para a ordem alfabética do português, use `Collator.getInstance(Locale.forLanguageTag("pt-BR"))`.
- Um `Comparator` define uma ordem externa: `Comparator.comparing(...)`, `comparingInt(...)`, `.reversed()` e `.thenComparing(...)`.
- `Pessoa::getNome` é uma referência de método, um atalho para `p -> p.getNome()`.
- A ordenação é **estável**: empatados mantêm a ordem anterior.
- Para dar ordem natural à sua classe, implemente `Comparable` e o método `compareTo`, que devolve negativo, zero ou positivo. Sem isso, `Collections.sort` não compila para a sua classe.
