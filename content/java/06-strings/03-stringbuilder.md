# StringBuilder

Na aula anterior, o exercício das iniciais montou um texto dentro de um laço com `+=`. Funciona, mas lembre que Strings são imutáveis: cada `+=` cria uma **String nova**, copia todo o texto anterior para ela e acrescenta o pedaço novo. A String antiga é descartada.

```java
String texto = "";
for (int i = 1; i <= 3; i++) {
    texto += i + " ";
}
```

```text
volta 1:  ""      →  "1 "        (cria uma String nova)
volta 2:  "1 "    →  "1 2 "      (cria outra, copiando "1 ")
volta 3:  "1 2 "  →  "1 2 3 "    (cria outra, copiando "1 2 ")
```

Com 3 voltas, não faz diferença. Com 100 mil voltas, o programa cria 100 mil Strings, cada uma maior que a anterior, e passa a maior parte do tempo copiando texto. Para esses casos existe o **`StringBuilder`**.

## Um texto que muda

O `StringBuilder` (montador de String) é um texto **mutável**: os métodos dele alteram o **próprio objeto**, em vez de criar um novo. Pense na diferença entre escrever num quadro branco, em que você acrescenta e apaga no mesmo lugar, e imprimir uma folha nova a cada mudança.

```java
public class Montador {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 3; i++) {
            sb.append(i).append(" ");
        }
        String resultado = sb.toString().trim();
        System.out.println("[" + resultado + "]");
    }
}
```

Saída esperada:

```text
[1 2 3]
```

1. `new StringBuilder()` cria um builder vazio. Diferente de `String`, ele precisa ser criado com `new`.
2. `sb.append(i)` acrescenta o número no fim do **mesmo** objeto. Nenhuma String nova é criada a cada volta.
3. `sb.toString()` gera a `String` final, uma única vez, depois do laço.
4. `.trim()` remove o espaço que sobrou no fim.

## Métodos principais

| Método | O que faz |
|---|---|
| `append(x)` | acrescenta `x` no fim; aceita textos, números, `char`, `boolean`... |
| `insert(i, x)` | insere `x` na posição `i` |
| `reverse()` | inverte o texto |
| `deleteCharAt(i)` | remove o caractere da posição `i` |
| `setCharAt(i, c)` | troca o caractere da posição `i` |
| `length()` | devolve quantos caracteres há |
| `charAt(i)` | devolve o caractere da posição `i` |
| `toString()` | gera a `String` com o conteúdo atual |

```java
public class Operacoes {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");
        sb.append("!");
        System.out.println(sb);

        sb.insert(0, "Oi, ");
        System.out.println(sb);

        sb.deleteCharAt(sb.length() - 1);
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
    }
}
```

Saída esperada:

```text
Java!
Oi, Java!
Oi, Java
avaJ ,iO
```

- `new StringBuilder("Java")` cria o builder já com um texto inicial.
- `insert(0, "Oi, ")` insere no começo, na posição 0.
- `deleteCharAt(sb.length() - 1)` remove o último caractere, o `!`.
- `reverse()` inverte a ordem de todos os caracteres.
- `System.out.println(sb)` mostra o conteúdo, porque o `println` chama o `toString()` do builder.

Repare que nenhuma dessas linhas tem `sb = ...`. Como o objeto é mutável, os métodos o alteram diretamente. Compare com `String`, em que `s.toUpperCase()` sem guardar o resultado não fazia nada.

## Encadeando chamadas

Os métodos que alteram o builder, como `append`, `insert` e `reverse`, **devolvem o próprio `StringBuilder`**. Por isso, dá para encadear várias chamadas numa linha, como você viu em `sb.append(i).append(" ")`:

```java
public class Encadear {
    public static void main(String[] args) {
        String texto = new StringBuilder("abc").reverse().append("!").toString();
        System.out.println(texto);

        StringBuilder linha = new StringBuilder();
        linha.append("Nome: ").append("Ana").append(" | Idade: ").append(30);
        System.out.println(linha);
    }
}
```

Saída esperada:

```text
cba!
Nome: Ana | Idade: 30
```

Em `new StringBuilder("abc").reverse().append("!")`, primeiro `reverse()` transforma `abc` em `cba`, e depois `append("!")` acrescenta no fim.

## Quando usar `StringBuilder`

> [!TIP]
> Para juntar poucos pedaços numa linha só, como `"Olá, " + nome + "!"`, use `+`: é mais legível, e o compilador já cuida da eficiência. Reserve o `StringBuilder` para textos **montados aos poucos**, principalmente dentro de laços, ou quando precisar de operações como `insert` e `reverse`.

Um exemplo típico: montar uma linha com os itens de uma lista, separados por vírgula, sem vírgula sobrando no fim.

```java
import java.util.*;

public class ListaComVirgulas {
    public static void main(String[] args) {
        List<String> itens = List.of("arroz", "feijão", "café");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < itens.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(itens.get(i));
        }
        System.out.println(sb);
    }
}
```

Saída esperada:

```text
arroz, feijão, café
```

A vírgula é acrescentada **antes** de cada item, exceto do primeiro. (Para este caso específico, `String.join(", ", itens)` faz o mesmo numa linha. O padrão com `StringBuilder` serve quando a montagem envolve mais regras.)

> [!NOTE]
> `StringBuilder` não sobrescreve `equals`: dois builders com o mesmo texto **não** são considerados iguais, porque a comparação é por referência. Para comparar o conteúdo, converta antes: `sb1.toString().equals(sb2.toString())`.

## Pratique

**1.** Sem executar, diga o que este trecho imprime:

```java
StringBuilder sb = new StringBuilder("casa");
sb.insert(0, "A ");
sb.append(" azul");
sb.setCharAt(2, 'C');
System.out.println(sb + " " + sb.length());
```

<details>
<summary>Ver resposta</summary>

```text
A Casa azul 11
```

Depois do `insert`: `A casa`. Depois do `append`: `A casa azul`. O `setCharAt(2, 'C')` troca o `c` (posição 2) por `C`. O texto final tem 11 caracteres.

</details>

**2.** Qual destas formas monta melhor um texto com 10 mil números, um por linha? (a) `String s = ""; ... s += n + "\n";` dentro do laço; (b) `StringBuilder sb = new StringBuilder(); ... sb.append(n).append("\n");` dentro do laço.

<details>
<summary>Ver resposta</summary>

(b). Com `StringBuilder`, o mesmo objeto recebe todos os números. Com `+=`, cada volta cria uma String nova e copia todo o texto anterior.

</details>

**3.** Crie o programa `Palindromo.java` que confira se uma palavra é um palíndromo, ou seja, se é igual de trás para frente. Teste com `"arara"` e `"java"`:

```text
arara: true
java: false
```

<details>
<summary>Ver uma pista</summary>

Crie um `StringBuilder` com a palavra, chame `reverse()`, converta com `toString()` e compare com a palavra original usando `equals`. Um método `static boolean ehPalindromo(String palavra)` deixa o `main` mais limpo.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Palindromo {
    public static void main(String[] args) {
        System.out.println("arara: " + ehPalindromo("arara"));
        System.out.println("java: " + ehPalindromo("java"));
    }

    static boolean ehPalindromo(String palavra) {
        String invertida = new StringBuilder(palavra).reverse().toString();
        return palavra.equals(invertida);
    }
}
```

Saída esperada:

```text
arara: true
java: false
```

O `toString()` é necessário porque `equals` entre uma `String` e um `StringBuilder` dá `false`, mesmo com o mesmo texto.

</details>

## Resumo

- Como `String` é imutável, cada `+=` cria uma String nova. Em laços, isso desperdiça tempo e memória.
- `StringBuilder` é um texto **mutável**: os métodos alteram o próprio objeto. Ele é criado com `new`.
- Principais métodos: `append`, `insert`, `reverse`, `deleteCharAt`, `setCharAt`, `length` e `toString`.
- Os métodos que alteram o builder devolvem o próprio builder, por isso as chamadas podem ser encadeadas.
- Use `+` para juntar poucos pedaços; use `StringBuilder` para montar textos aos poucos, em laços.
- `StringBuilder` não sobrescreve `equals`. Para comparar, use `toString()` antes.
