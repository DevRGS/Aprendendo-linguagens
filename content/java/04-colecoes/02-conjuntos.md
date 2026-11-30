# Conjuntos

Algumas perguntas aparecem o tempo todo em programas: "este e-mail já foi cadastrado?", "quais cidades diferentes aparecem nesta lista de pedidos?", "este aluno já respondeu à chamada?". Em todas, o que importa é **se** um item está presente, e não quantas vezes ele aparece nem em que posição.

Para isso existe o **conjunto** (`Set`): uma coleção que **não guarda repetidos**. É a mesma ideia de conjunto da matemática: `{1, 2, 3}` e `{1, 2, 2, 3}` são o mesmo conjunto.

## Criando e usando um conjunto

```java
import java.util.*;

public class Tags {
    public static void main(String[] args) {
        Set<String> tags = new HashSet<>();
        System.out.println(tags.add("java"));
        System.out.println(tags.add("sql"));
        System.out.println(tags.add("java"));

        System.out.println(tags.size());
        System.out.println(tags.contains("sql"));
        System.out.println(tags.contains("python"));

        tags.remove("sql");
        System.out.println(tags);
    }
}
```

Saída esperada:

```text
true
true
false
2
true
false
[java]
```

Acompanhe:

1. `add("java")` devolve `true`: o item entrou.
2. `add("sql")` devolve `true`: também entrou.
3. O segundo `add("java")` devolve `false`: `java` já estava no conjunto, então nada muda.
4. O conjunto tem 2 itens, e não 3.
5. `contains` responde se um item está presente. Essa é a operação em que os conjuntos são especialmente rápidos.
6. `remove` tira um item.

Como nas listas, `Set` é a **interface**, e `HashSet` é a implementação mais usada. Os métodos principais são `add`, `remove`, `contains`, `size`, `isEmpty` e `clear`.

> [!NOTE]
> Um conjunto **não tem posições**. Não existe `get(0)` em um `Set`, porque os itens não ficam numerados. Para ver todos os itens, percorra o conjunto com `for-each` ou imprima-o com `println`.

### Usando o retorno de `add`

O `boolean` devolvido por `add` é útil para detectar repetições enquanto você adiciona:

```java
import java.util.*;

public class Cadastro {
    public static void main(String[] args) {
        String[] emails = {"ana@ex.com", "bia@ex.com", "ana@ex.com"};
        Set<String> cadastrados = new HashSet<>();
        for (String email : emails) {
            if (cadastrados.add(email)) {
                System.out.println("Cadastrado: " + email);
            } else {
                System.out.println("Já existe: " + email);
            }
        }
    }
}
```

Saída esperada:

```text
Cadastrado: ana@ex.com
Cadastrado: bia@ex.com
Já existe: ana@ex.com
```

## Três implementações, três ordens

A interface `Set` tem três implementações principais. Todas recusam repetidos; a diferença está na **ordem** em que os itens aparecem quando você percorre ou imprime o conjunto:

| Implementação | Ordem ao percorrer |
|---|---|
| `HashSet` | nenhuma ordem garantida (é a mais rápida) |
| `LinkedHashSet` | a ordem em que os itens foram inseridos |
| `TreeSet` | a ordem natural: números em ordem crescente; textos pela ordem dos códigos dos caracteres |

```java
import java.util.*;

public class Ordens {
    public static void main(String[] args) {
        List<String> entrada = List.of("uva", "maçã", "banana", "uva");

        Set<String> porInsercao = new LinkedHashSet<>(entrada);
        Set<String> ordenado = new TreeSet<>(entrada);

        System.out.println(porInsercao);
        System.out.println(ordenado);
    }
}
```

Saída esperada:

```text
[uva, maçã, banana]
[banana, maçã, uva]
```

Os dois conjuntos foram criados a partir da mesma lista, que tem `uva` repetida. Ambos descartaram a repetição. O `LinkedHashSet` manteve a ordem de chegada; o `TreeSet` ordenou.

Passar uma coleção para o construtor, como em `new TreeSet<>(entrada)`, cria o conjunto já com todos os itens dela. Isso vale para todas as coleções.

> [!WARNING]
> Não conte com a ordem de um `HashSet`. Ela depende de cálculos internos e pode mudar quando você acrescenta itens ou troca de versão do Java. Se a ordem importa, use `LinkedHashSet` ou `TreeSet`.

### A ordem natural de textos não é a alfabética

O `TreeSet` ordena textos comparando os **códigos Unicode** dos caracteres, um a um. Nessa tabela, todas as letras maiúsculas sem acento (A a Z) vêm antes de todas as minúsculas (a a z), e as letras acentuadas vêm depois do `z`. Por isso:

```java
import java.util.*;

public class OrdemNatural {
    public static void main(String[] args) {
        System.out.println(new TreeSet<>(List.of("ana", "Bia", "Caio")));
        System.out.println(new TreeSet<>(List.of("ética", "faca", "zebra")));
    }
}
```

Saída esperada:

```text
[Bia, Caio, ana]
[faca, zebra, ética]
```

`ana` foi para o fim por começar com minúscula, e `ética` também, por começar com uma letra acentuada. A aula de ordenação mostra como ordenar em ordem alfabética de verdade, respeitando o português.

## Tirando os repetidos de uma lista

Um uso muito comum de conjuntos é eliminar repetições. Basta criar um conjunto a partir da lista:

```java
import java.util.*;

public class SemRepetidos {
    public static void main(String[] args) {
        List<Integer> comRepetidos = List.of(3, 1, 3, 2, 1);
        Set<Integer> unicos = new LinkedHashSet<>(comRepetidos);
        System.out.println(unicos);

        List<Integer> deVoltaEmLista = new ArrayList<>(unicos);
        System.out.println(deVoltaEmLista.get(0));
    }
}
```

Saída esperada:

```text
[3, 1, 2]
3
```

O `LinkedHashSet` mantém a ordem da primeira aparição de cada número. Se você precisar de posições de novo, crie uma lista a partir do conjunto.

## Objetos das suas classes: `equals` e `hashCode`

Como o conjunto sabe que dois itens são "o mesmo"? Para textos e números, é intuitivo: `"java"` é igual a `"java"`. Para objetos das suas classes, o `HashSet` usa dois métodos herdados de `Object`:

- `equals(outro)`: responde se dois objetos devem ser considerados iguais.
- `hashCode()`: devolve um número calculado a partir do objeto, usado pelo `HashSet` para encontrar itens rapidamente.

`String`, `Integer` e as outras classes da biblioteca já sobrescrevem esses métodos comparando o **conteúdo**. Mas uma classe sua herda as versões de `Object`, que comparam **referências**, como o `==`. Resultado: dois objetos com os mesmos dados contam como diferentes.

```java
import java.util.*;

public class SemEquals {
    public static void main(String[] args) {
        Set<Ponto> pontos = new HashSet<>();
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(1, 2));
        System.out.println(pontos.size());
    }
}

class Ponto {
    int x;
    int y;

    Ponto(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
```

Saída esperada:

```text
2
```

Os dois pontos têm as mesmas coordenadas, mas foram criados com dois `new`. Sem `equals` e `hashCode` próprios, o conjunto guarda os dois. Para que pontos com as mesmas coordenadas contem como um só, a classe precisa sobrescrever os dois métodos:

```java
import java.util.*;

public class ComEquals {
    public static void main(String[] args) {
        Set<Ponto> pontos = new HashSet<>();
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(1, 2));
        System.out.println(pontos.size());
    }
}

class Ponto {
    int x;
    int y;

    Ponto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object outro) {
        if (!(outro instanceof Ponto)) {
            return false;
        }
        Ponto p = (Ponto) outro;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
```

Saída esperada:

```text
1
```

- `equals` recebe um `Object` qualquer, porque é assim que ele é declarado em `Object`. Se o parâmetro fosse `Ponto`, seria um método novo (sobrecarga), e não uma sobrescrita; o `@Override` acusaria o engano. No método, se `outro` não for um `Ponto`, não pode ser igual. Se for, faz o cast (como na aula de herança) e compara as coordenadas.
- `hashCode` usa `Objects.hash(x, y)`, um método pronto que calcula um número a partir dos atributos.

> [!IMPORTANT]
> Sobrescreva **sempre os dois juntos**, usando os mesmos atributos. Objetos iguais pelo `equals` precisam ter o mesmo `hashCode`; senão, o `HashSet` não os encontra. Os editores de código geram esses métodos automaticamente, e os *records*, do módulo Java Moderno, já vêm com `equals` e `hashCode` prontos.

## Pratique

**1.** Sem executar, diga o que este trecho imprime:

```java
Set<Integer> s = new TreeSet<>();
s.add(5);
s.add(1);
s.add(5);
s.add(3);
System.out.println(s + " " + s.size());
```

<details>
<summary>Ver resposta</summary>

```text
[1, 3, 5] 3
```

O segundo `5` é descartado, e o `TreeSet` mantém os números em ordem crescente.

</details>

**2.** Qual implementação de `Set` você usaria em cada caso? (a) Mostrar as cidades dos pedidos na ordem em que apareceram pela primeira vez. (b) Mostrar as palavras de um texto em ordem natural (alfabética simples, sem se preocupar com acentos). (c) Só verificar rapidamente se um código já foi usado.

<details>
<summary>Ver resposta</summary>

(a) `LinkedHashSet`; (b) `TreeSet`; (c) `HashSet`.

</details>

**3.** Crie o programa `Chamada.java`. O array `String[] respostas = {"Ana", "Caio", "Ana", "Bia", "Caio", "Ana"};` registra quem respondeu à chamada, com repetições. Mostre os presentes em ordem de chegada, sem repetições, e quantos são:

```text
Presentes: [Ana, Caio, Bia]
Total: 3
```

<details>
<summary>Ver uma pista</summary>

Crie um `LinkedHashSet<String>` vazio e adicione cada nome com um `for-each`. Os repetidos são ignorados sozinhos.

</details>

<details>
<summary>Ver solução</summary>

```java
import java.util.*;

public class Chamada {
    public static void main(String[] args) {
        String[] respostas = {"Ana", "Caio", "Ana", "Bia", "Caio", "Ana"};
        Set<String> presentes = new LinkedHashSet<>();
        for (String nome : respostas) {
            presentes.add(nome);
        }
        System.out.println("Presentes: " + presentes);
        System.out.println("Total: " + presentes.size());
    }
}
```

Saída esperada:

```text
Presentes: [Ana, Caio, Bia]
Total: 3
```

</details>

## Resumo

- Um `Set` **não guarda repetidos**. `add` devolve `false` quando o item já estava lá.
- Conjuntos não têm posições: não existe `get(i)`. A operação forte é `contains`.
- `HashSet`: nenhuma ordem garantida. `LinkedHashSet`: ordem de inserção. `TreeSet`: ordem natural.
- A ordem natural de textos segue os códigos Unicode: maiúsculas antes de minúsculas e acentuadas depois do `z`.
- `new LinkedHashSet<>(lista)` remove repetições mantendo a ordem da primeira aparição.
- Para objetos das suas classes, o `HashSet` usa `equals` e `hashCode`. Sem sobrescrevê-los, objetos com os mesmos dados contam como diferentes.
