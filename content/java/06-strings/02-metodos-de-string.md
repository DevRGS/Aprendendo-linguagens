# Métodos de String

A classe `String` tem dezenas de métodos prontos para as tarefas mais comuns com textos: medir, procurar, recortar, trocar trechos, dividir em partes, formatar números. Conhecer esses métodos poupa muito trabalho: em vez de escrever um laço para procurar uma palavra, você chama `contains`.

Lembre da aula anterior: como Strings são imutáveis, todos os métodos que "transformam" um texto **devolvem uma String nova**, e a original continua igual.

## Posições começam em 0

Cada caractere de uma String ocupa uma posição, chamada **índice**. Como nos arrays, a contagem começa em **0**:

```text
P  r  o  g  r  a  m  a  r
0  1  2  3  4  5  6  7  8
```

O texto `"Programar"` tem 9 caracteres, nas posições de 0 a 8. O último caractere está sempre na posição `length() - 1`.

## Medir e acessar

| Método | O que devolve | Exemplo | Resultado |
|---|---|---|---|
| `length()` | o número de caracteres | `"Programar".length()` | `9` |
| `charAt(i)` | o caractere (`char`) da posição `i` | `"Programar".charAt(3)` | `'g'` |
| `isEmpty()` | se o texto tem tamanho zero | `"".isEmpty()` | `true` |
| `isBlank()` (Java 11+) | se o texto está vazio ou só tem espaços | `"   ".isBlank()` | `true` |

`isEmpty()` só é `true` para a String de tamanho zero: `"   ".isEmpty()` é `false`, porque o texto tem 3 espaços. Para conferir se alguém deixou um campo em branco, `isBlank()` costuma ser o mais adequado.

Com `length()` e `charAt()`, você percorre um texto caractere por caractere, como faria com um array:

```java
public class Vogais {
    public static void main(String[] args) {
        String frase = "Programar em Java";
        int vogais = 0;
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if ("aeiouAEIOU".indexOf(c) >= 0) {
                vogais++;
            }
        }
        System.out.println("Vogais: " + vogais);
    }
}
```

Saída esperada:

```text
Vogais: 6
```

Para cada posição, o programa pega o caractere e confere se ele aparece no texto `"aeiouAEIOU"`. O `indexOf`, explicado a seguir, devolve `-1` quando não encontra, então `>= 0` significa "encontrou".

> [!IMPORTANT]
> Em `String`, `length()` é um **método**, com parênteses. Em arrays, `length` é um **atributo**, sem parênteses. E, nas coleções, o tamanho é `size()`. Vale a pena memorizar os três.

## Procurar

| Método | O que devolve | Exemplo | Resultado |
|---|---|---|---|
| `indexOf(x)` | a posição da **primeira** ocorrência, ou `-1` | `"banana".indexOf("na")` | `2` |
| `lastIndexOf(x)` | a posição da **última** ocorrência, ou `-1` | `"banana".lastIndexOf("na")` | `4` |
| `indexOf(x)` | `-1` quando não encontra | `"banana".indexOf("x")` | `-1` |
| `contains(x)` | se o trecho aparece no texto | `"banana".contains("nan")` | `true` |
| `startsWith(x)` | se o texto começa com o trecho | `"banana".startsWith("ba")` | `true` |
| `endsWith(x)` | se o texto termina com o trecho | `"banana".endsWith("na")` | `true` |

Em `"banana".indexOf("na")`, a busca começa pela esquerda: `b` (0), `a` (1), `n` (2). O primeiro `"na"` começa na posição 2. O segundo, na posição 4, é o que `lastIndexOf` encontra.

Todas essas buscas diferenciam maiúsculas de minúsculas: `"Banana".startsWith("ba")` é `false`. Para buscar sem diferenciar, converta os dois textos para minúsculas antes.

## Recortar e transformar

| Método | O que devolve | Exemplo | Resultado |
|---|---|---|---|
| `substring(i, f)` | o trecho da posição `i` até `f - 1` | `"Programar".substring(0, 3)` | `"Pro"` |
| `substring(i)` | o trecho da posição `i` até o fim | `"Programar".substring(3)` | `"gramar"` |
| `toUpperCase()` | o texto em maiúsculas | `"Oi".toUpperCase()` | `"OI"` |
| `toLowerCase()` | o texto em minúsculas | `"Oi".toLowerCase()` | `"oi"` |
| `trim()` | o texto sem espaços nas pontas | `"  Oi  ".trim()` | `"Oi"` |
| `strip()` (Java 11+) | o texto sem espaços nas pontas | `"  Oi  ".strip()` | `"Oi"` |
| `replace(a, b)` | o texto com cada `a` trocado por `b` | `"banana".replace("a", "o")` | `"bonono"` |
| `repeat(n)` (Java 11+) | o texto repetido `n` vezes | `"ab".repeat(3)` | `"ababab"` |

### Entendendo o `substring`

O `substring(inicio, fim)` é o método que mais confunde no começo, porque a posição `fim` **não entra** no resultado. Uma forma de pensar: os números indicam os "cortes" **entre** os caracteres, e o trecho fica entre o corte `inicio` e o corte `fim`:

```text
 | P | r | o | g | r | a | m | a | r |
 0   1   2   3   4   5   6   7   8   9

substring(0, 3)  →  do corte 0 ao corte 3  →  "Pro"
substring(3)     →  do corte 3 até o fim   →  "gramar"
```

Uma vantagem dessa regra: o tamanho do trecho é sempre `fim - inicio`. Em `substring(0, 3)`, são 3 caracteres.

> [!NOTE]
> `trim()` e `strip()` tiram espaços, tabulações e quebras de linha das pontas, mas não do meio do texto. A diferença entre eles é que `strip()` também reconhece espaços especiais do padrão Unicode, que o `trim()` deixa passar. Em código novo, prefira `strip()`.

### Combinando métodos

Como cada método devolve uma String, você pode chamar outro método no resultado, numa mesma linha. Essa técnica se chama **encadeamento**:

```java
public class Encadeamento {
    public static void main(String[] args) {
        String entrada = "   ana souza   ";
        String nome = entrada.strip().toUpperCase();
        System.out.println("[" + nome + "]");

        String email = "Ana.Souza@Exemplo.com";
        String usuario = email.substring(0, email.indexOf("@")).toLowerCase();
        System.out.println(usuario);
    }
}
```

Saída esperada:

```text
[ANA SOUZA]
ana.souza
```

Leia da esquerda para a direita. Em `entrada.strip().toUpperCase()`, primeiro os espaços das pontas são removidos, e depois o resultado vira maiúsculas. Na segunda parte, `email.indexOf("@")` encontra a posição do `@` (9), `substring(0, 9)` pega tudo antes dele, e `toLowerCase()` deixa em minúsculas.

## Dividir e juntar

`split(separador)` divide um texto em partes e devolve um **array** de Strings. `String.join(separador, partes)` faz o caminho contrário: junta as partes com o separador entre elas.

```java
public class DividirJuntar {
    public static void main(String[] args) {
        String linha = "Ana;Bia;Caio";
        String[] partes = linha.split(";");
        System.out.println(partes.length);
        System.out.println(partes[1]);

        String junto = String.join(", ", partes);
        System.out.println(junto);
    }
}
```

Saída esperada:

```text
3
Bia
Ana, Bia, Caio
```

`split` é muito útil para ler dados em formato de texto, como linhas de uma planilha exportada, em que os campos vêm separados por `;` ou `,`. `String.join` também aceita uma lista: `String.join(", ", List.of("Ana", "Bia"))` dá `"Ana, Bia"`.

> [!CAUTION]
> O separador do `split` é uma **expressão regular**, uma linguagem para descrever padrões de texto em que alguns caracteres têm significado especial. O ponto, por exemplo, quer dizer "qualquer caractere". Por isso, `"a.b.c".split(".")` devolve um array **vazio**: todo caractere vira separador, sobram só pedaços vazios, e o `split` descarta os vazios do fim. Para dividir no ponto de verdade, coloque `\\` antes dele: `"a.b.c".split("\\.")` devolve `[a, b, c]`. São duas barras porque, dentro de um texto Java, `\\` vira uma barra só; a expressão regular recebe `\.`, que significa "um ponto de verdade". Os caracteres `|`, `*`, `+`, `?` e `$` também precisam de `\\` antes: sem as barras, alguns dão resultados estranhos (`"a|b".split("|")` separa cada caractere) e outros (`*`, `+`, `?`) lançam `PatternSyntaxException`.

## Formatando textos com números

Juntar textos e números com `+` funciona, mas fica difícil controlar o formato, como o número de casas decimais. `String.format` monta um texto a partir de um **modelo** com marcadores, que são substituídos pelos valores, na ordem:

```java
public class Formatar {
    public static void main(String[] args) {
        String msg = String.format("%s tirou %.2f", "Ana", 8.456);
        System.out.println(msg);
        System.out.printf("%d itens custam R$ %.2f%n", 3, 12.5);
    }
}
```

Num computador configurado em português do Brasil, a saída é:

```text
Ana tirou 8,46
3 itens custam R$ 12,50
```

| Marcador | Recebe | Exemplo |
|---|---|---|
| `%s` | um texto (ou qualquer valor) | `"Ana"` |
| `%d` | um número inteiro | `3` |
| `%.2f` | um número decimal, com 2 casas (arredondado) | `8.456` vira `8,46` |
| `%n` | uma quebra de linha | |

`System.out.printf(...)` funciona como `String.format`, mas imprime direto, em vez de devolver o texto. Ele não pula linha sozinho; por isso o modelo termina com `%n`.

O separador decimal do `format` e do `printf` segue o **idioma do sistema**: num computador em português, `8,46`; num em inglês, `8.46`. Para fixar o formato, informe o idioma como primeiro argumento:

```java
import java.util.Locale;

public class FormatarFixo {
    public static void main(String[] args) {
        System.out.println(String.format(Locale.US, "%.2f", 8.456));
        System.out.println(String.format(Locale.forLanguageTag("pt-BR"), "%.2f", 8.456));
    }
}
```

Saída esperada:

```text
8.46
8,46
```

Desde o Java 15, também dá para escrever o modelo primeiro e chamar `formatted` nele: `"%s tirou %.2f".formatted("Ana", 8.456)`.

## Pratique

**1.** Sem executar, diga o resultado de cada expressão: `"computador".substring(3, 6)`, `"computador".charAt(0)`, `"computador".indexOf("o")`, `"computador".lastIndexOf("o")`.

<details>
<summary>Ver resposta</summary>

`"put"`, `'c'`, `1` e `8`. Em `substring(3, 6)`, entram as posições 3, 4 e 5.

</details>

**2.** Qual é o valor de cada expressão? `" Oi ".trim().length()`, `"   ".isEmpty()`, `"a-b-c".split("-").length`, `"Java".replace("a", "")`.

<details>
<summary>Ver resposta</summary>

`2`, `false`, `3` e `"Jv"`.

</details>

**3.** Crie o programa `Iniciais.java` que, a partir de `String nome = "maria da silva santos";`, mostre as iniciais de cada palavra em maiúsculas, separadas por pontos:

```text
M.D.S.S.
```

<details>
<summary>Ver uma pista</summary>

Divida o nome com `split(" ")`. Para cada palavra, pegue `charAt(0)`, junte num texto com um ponto depois e, no fim, converta tudo para maiúsculas.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Iniciais {
    public static void main(String[] args) {
        String nome = "maria da silva santos";
        String iniciais = "";
        for (String palavra : nome.split(" ")) {
            iniciais += palavra.charAt(0) + ".";
        }
        System.out.println(iniciais.toUpperCase());
    }
}
```

Saída esperada:

```text
M.D.S.S.
```

Juntar um `char` com uma String usando `+` resulta numa String. Na próxima aula, você vai ver uma forma mais eficiente de montar textos dentro de laços.

</details>

## Resumo

- As posições começam em 0. `length()` dá o tamanho, e `charAt(i)` dá o caractere da posição `i`.
- `isEmpty()`: tamanho zero. `isBlank()` (Java 11+): vazio ou só espaços.
- Buscas: `indexOf` (primeira ocorrência ou `-1`), `lastIndexOf`, `contains`, `startsWith` e `endsWith`.
- `substring(inicio, fim)` vai de `inicio` até `fim - 1`; o fim não entra.
- Transformações devolvem Strings novas: `toUpperCase`, `toLowerCase`, `trim`, `strip`, `replace` e `repeat`. Elas podem ser encadeadas.
- `split` divide um texto num array, usando uma expressão regular: para dividir no ponto, use `split("\\.")`. `String.join` junta as partes.
- `String.format` e `printf` usam marcadores como `%s`, `%d`, `%.2f` e `%n`. O separador decimal segue o idioma do sistema, a menos que você informe um `Locale`.
