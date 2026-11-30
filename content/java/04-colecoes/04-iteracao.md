# Percorrendo coleções

Quase tudo o que se faz com uma coleção envolve passar pelos itens, um por um: mostrar todos, somar valores, procurar algo, filtrar. Você já viu o `for-each` com arrays e listas. Nesta aula você vai conhecer as formas de percorrer cada tipo de coleção, entender um erro muito comum (alterar a coleção enquanto ela é percorrida) e aprender as formas seguras de remover itens.

## `for-each`: o jeito mais comum

O `for-each` funciona com qualquer coleção: listas, conjuntos e o `entrySet()` dos mapas. A cada volta, a variável recebe o próximo item:

```java
import java.util.*;

public class ForEach {
    public static void main(String[] args) {
        List<String> nomes = List.of("Ana", "Bia", "Caio");
        for (String nome : nomes) {
            System.out.println("Olá, " + nome);
        }

        Set<Integer> numeros = new TreeSet<>(List.of(30, 10, 20));
        int soma = 0;
        for (int n : numeros) {
            soma += n;
        }
        System.out.println("Soma: " + soma);
    }
}
```

Saída esperada:

```text
Olá, Ana
Olá, Bia
Olá, Caio
Soma: 60
```

O `for-each` é a melhor escolha quando você quer **ler** todos os itens, do começo ao fim, sem precisar saber a posição de cada um.

## `for` com índice

Nas listas, que têm posições, você também pode usar o `for` tradicional, com um contador de 0 até `size() - 1`. Use quando precisar da posição, por exemplo para numerar os itens ou comparar um item com o seguinte:

```java
import java.util.*;

public class ComIndice {
    public static void main(String[] args) {
        List<String> nomes = List.of("Ana", "Bia", "Caio");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println((i + 1) + ". " + nomes.get(i));
        }
    }
}
```

Saída esperada:

```text
1. Ana
2. Bia
3. Caio
```

Lembre: nas listas, o tamanho é `size()`, um método. Conjuntos e mapas não têm posições, então só podem ser percorridos com `for-each` ou com um `Iterator`, que você verá a seguir.

## Não remova dentro do `for-each`

Imagine uma lista com alguns nomes vazios que você quer remover. A primeira ideia costuma ser esta:

```java
import java.util.*;

public class RemoverErrado {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("", "Ana", "", "Bia"));
        for (String n : nomes) {
            if (n.isEmpty()) {
                nomes.remove(n);
            }
        }
        System.out.println(nomes);
    }
}
```

```text
Exception in thread "main" java.util.ConcurrentModificationException
	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
	at RemoverErrado.main(RemoverErrado.java:6)
```

O programa compila, mas para com `ConcurrentModificationException` ("exceção de modificação concorrente"). Por baixo dos panos, o `for-each` usa um objeto que acompanha a posição atual na lista. Quando você remove um item pela própria lista, as posições mudam sem que esse objeto saiba, e ele se perde. Para evitar resultados errados, o Java interrompe o laço na volta seguinte.

> [!CAUTION]
> Alterar uma coleção (com `add` ou `remove`) enquanto um `for-each` a percorre é um erro. Na maioria dos casos, o Java lança `ConcurrentModificationException`. Em alguns casos, o laço termina antes da hora e **pula itens sem avisar**: começando com `["Ana", "", ""]`, o resultado seria `[Ana, ]`, com um nome vazio que sobrou. Os dois casos têm a mesma solução, mostrada a seguir.

## Removendo com um `Iterator`

Um `Iterator` (iterador) é um objeto que percorre uma coleção passo a passo e **sabe remover o item atual** com segurança. É ele que o `for-each` usa escondido; usando-o diretamente, você ganha acesso ao `remove`. Ele tem três métodos:

| Método | O que faz |
|---|---|
| `hasNext()` | responde se ainda há itens pela frente |
| `next()` | avança e devolve o próximo item |
| `remove()` | remove o item devolvido pelo último `next()` |

```java
import java.util.*;

public class RemoverComIterator {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("", "Ana", "", "Bia"));
        Iterator<String> it = nomes.iterator();
        while (it.hasNext()) {
            String n = it.next();
            if (n.isEmpty()) {
                it.remove();
            }
        }
        System.out.println(nomes);
    }
}
```

Saída esperada:

```text
[Ana, Bia]
```

1. `nomes.iterator()` cria o iterador, posicionado antes do primeiro item.
2. `while (it.hasNext())` repete enquanto houver itens.
3. `it.next()` avança e devolve o item atual.
4. Se o item estiver vazio, `it.remove()` o remove pelo próprio iterador, que ajusta sua posição e continua sem se perder.

O `Iterator` funciona com listas e conjuntos. Para mapas, use `mapa.entrySet().iterator()`, `mapa.keySet().iterator()` ou `mapa.values().iterator()`.

## Removendo com `removeIf` (Java 8+)

Para o caso mais comum, "remova todos os itens que satisfazem uma condição", existe um atalho de uma linha:

```java
import java.util.*;

public class RemoverComRemoveIf {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("", "Ana", "", "Bia"));
        nomes.removeIf(n -> n.isEmpty());
        System.out.println(nomes);

        List<Integer> numeros = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        numeros.removeIf(x -> x % 2 == 0);
        System.out.println(numeros);
    }
}
```

Saída esperada:

```text
[Ana, Bia]
[1, 3, 5]
```

O que está entre os parênteses de `removeIf` é uma **lambda**: um pequeno método sem nome, escrito no próprio lugar onde é usado. Leia `n -> n.isEmpty()` assim:

```text
     n      ->      n.isEmpty()
     │      │           │
para cada  "dê"   esta condição
  item n
```

"Para cada item `n`, responda `n.isEmpty()`". O `removeIf` aplica essa pergunta a todos os itens e remove aqueles para os quais a resposta é `true`. Na segunda lista, `x -> x % 2 == 0` remove os números pares. O nome antes da seta (`n`, `x`) é escolhido por você, como o nome de um parâmetro.

O módulo Java Moderno explica as lambdas em detalhes. Por enquanto, basta reconhecer o formato `item -> condição`.

## Qual forma usar

| Objetivo | Forma recomendada |
|---|---|
| Ler todos os itens | `for-each` |
| Ler com a posição (listas) | `for` com índice |
| Remover itens que satisfazem uma condição | `removeIf` |
| Remover com uma lógica mais complexa, ou fazer outras coisas na mesma passada | `Iterator` com `it.remove()` |

## Pratique

**1.** Por que o trecho abaixo é um problema? Como reescrevê-lo com `removeIf`?

```java
List<Integer> idades = new ArrayList<>(List.of(15, 22, 17, 30));
for (Integer idade : idades) {
    if (idade < 18) {
        idades.remove(idade);
    }
}
```

<details>
<summary>Ver resposta</summary>

O trecho remove itens da lista enquanto o `for-each` a percorre, o que lança `ConcurrentModificationException` (ou pula itens). Com `removeIf`:

```java
idades.removeIf(idade -> idade < 18);
```

A lista fica `[22, 30]`.

</details>

**2.** Num `Iterator`, o que faz cada método: `hasNext()`, `next()` e `remove()`?

<details>
<summary>Ver resposta</summary>

`hasNext()` responde se ainda há itens; `next()` avança e devolve o próximo item; `remove()` remove o item devolvido pelo último `next()`.

</details>

**3.** Crie o programa `Filtro.java`. Comece com `List<String> palavras = new ArrayList<>(List.of("sol", "abacaxi", "mar", "computador", "lua"));`. Usando um `Iterator`, remova as palavras com mais de 3 letras e, na mesma passada, mostre cada palavra removida. No fim, mostre a lista:

```text
Removida: abacaxi
Removida: computador
[sol, mar, lua]
```

<details>
<summary>Ver uma pista</summary>

Dentro do `while (it.hasNext())`, guarde `it.next()` numa variável. Se `palavra.length() > 3`, mostre a mensagem e chame `it.remove()`.

</details>

<details>
<summary>Ver solução</summary>

```java
import java.util.*;

public class Filtro {
    public static void main(String[] args) {
        List<String> palavras = new ArrayList<>(List.of("sol", "abacaxi", "mar", "computador", "lua"));
        Iterator<String> it = palavras.iterator();
        while (it.hasNext()) {
            String palavra = it.next();
            if (palavra.length() > 3) {
                System.out.println("Removida: " + palavra);
                it.remove();
            }
        }
        System.out.println(palavras);
    }
}
```

Saída esperada:

```text
Removida: abacaxi
Removida: computador
[sol, mar, lua]
```

</details>

## Resumo

- `for-each` percorre listas, conjuntos e o `entrySet()` dos mapas. É a melhor forma de só ler os itens.
- `for` com índice (`i < lista.size()`) serve para listas, quando você precisa da posição.
- Remover ou adicionar itens dentro de um `for-each` lança `ConcurrentModificationException` ou pula itens.
- Para remover com segurança, use um `Iterator` (`hasNext`, `next` e `remove`) ou `removeIf`.
- `n -> n.isEmpty()` é uma **lambda**: "para cada item `n`, avalie esta condição".
