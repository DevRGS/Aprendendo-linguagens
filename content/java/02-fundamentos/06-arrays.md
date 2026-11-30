# Arrays

Suponha que você precise guardar as notas de 30 alunos. Criar 30 variáveis (`nota1`, `nota2`, ..., `nota30`) seria trabalhoso, e calcular a média exigiria somar as 30 uma a uma. Um **array** (também chamado de vetor) resolve isso: é uma única variável que guarda **vários valores do mesmo tipo**, cada um numa posição numerada.

## Como um array funciona

Pense numa fileira de armários numerados. Todos têm o mesmo tamanho, e cada um guarda um item. Para pegar um item, você diz o número do armário. Num array:

- Todos os elementos são do **mesmo tipo**: só `int`, ou só `String`, por exemplo.
- O **tamanho é fixo**, definido quando o array é criado. Não dá para acrescentar armários depois.
- Cada posição tem um número, chamado **índice**, e os índices **começam em 0**.

```text
nomes  →  ┌───────┬───────┬───────┐
          │ "Ana" │ "Bia" │"Caio" │
          └───────┴───────┴───────┘
índice →      0       1       2
```

## Criando arrays

Existem duas formas de criar um array. Quando você já conhece os valores, liste-os entre chaves:

```java
String[] nomes = {"Ana", "Bia", "Caio"};
int[] notas = {7, 9, 10, 6};
```

Quando você só sabe o tamanho, use `new` e informe a quantidade de posições entre colchetes:

```java
int[] numeros = new int[5];      // 5 posições, todas valendo 0
```

Os colchetes `[]` depois do tipo indicam que a variável é um array: `int[]` se lê "array de `int`".

## Lendo e alterando elementos

Use o nome do array seguido do índice entre colchetes:

```java
public class Armarios {
    public static void main(String[] args) {
        String[] nomes = {"Ana", "Bia", "Caio"};
        System.out.println(nomes[0]);
        System.out.println(nomes[2]);

        nomes[1] = "Beatriz";
        System.out.println(nomes[1]);

        System.out.println(nomes.length);
        System.out.println(nomes[nomes.length - 1]);
    }
}
```

Saída esperada:

```text
Ana
Caio
Beatriz
3
Caio
```

- `nomes[0]` é o **primeiro** elemento, porque a contagem começa em 0.
- `nomes[1] = "Beatriz";` **substitui** o valor da posição 1.
- `nomes.length` informa o **tamanho** do array: 3.
- O **último** elemento está sempre na posição `length - 1`. Num array de 3 elementos, os índices são 0, 1 e 2.

> [!IMPORTANT]
> Em arrays, `length` é um **atributo** e se escreve **sem parênteses**: `nomes.length`. Em `String`, `length()` é um **método**, com parênteses: `"Ana".length()`. Trocar um pelo outro é erro de compilação.

## Índice fora dos limites

Num array de tamanho 5, os índices válidos vão de **0 a 4**. Tentar acessar a posição 5, ou uma posição negativa, compila normalmente, mas interrompe o programa durante a execução:

```java
public class ForaDoLimite {
    public static void main(String[] args) {
        int[] numeros = new int[5];
        numeros[5] = 10;
    }
}
```

```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
	at ForaDoLimite.main(ForaDoLimite.java:4)
```

A mensagem é direta: "índice 5 fora dos limites para o tamanho 5". A segunda linha aponta onde o erro aconteceu: arquivo `ForaDoLimite.java`, linha 4.

> [!CAUTION]
> Esse erro costuma aparecer em laços que vão um passo além do fim, como `for (int i = 0; i <= numeros.length; i++)`. Com `<=`, a última volta usa `i` igual a `length`, que já está fora. Para percorrer um array, use `i < numeros.length`.

## Valores padrão

Um array criado com `new` não fica vazio: cada posição já recebe um **valor padrão**, conforme o tipo:

| Tipo dos elementos | Valor padrão |
|---|---|
| números (`int`, `double`, `long`...) | `0` (ou `0.0`) |
| `boolean` | `false` |
| `char` | o caractere nulo (`'\u0000'`) |
| objetos, como `String` | `null` (nenhum objeto) |

```java
public class Padroes {
    public static void main(String[] args) {
        int[] numeros = new int[3];
        boolean[] respostas = new boolean[2];
        String[] textos = new String[2];
        System.out.println(numeros[2]);
        System.out.println(respostas[0]);
        System.out.println(textos[1]);
    }
}
```

Saída esperada:

```text
0
false
null
```

Lembre da aula de variáveis: variáveis locais **não** recebem valor padrão, mas as posições de um array recebem.

## Percorrendo um array

Para fazer algo com cada elemento, use um laço. Existem dois jeitos.

Com o **`for` com índice**, você controla a posição e pode ler ou alterar cada elemento:

```java
public class Dobrar {
    public static void main(String[] args) {
        int[] valores = {3, 5, 8};
        for (int i = 0; i < valores.length; i++) {
            valores[i] = valores[i] * 2;
            System.out.println("Posição " + i + ": " + valores[i]);
        }
    }
}
```

Saída esperada:

```text
Posição 0: 6
Posição 1: 10
Posição 2: 16
```

Com o **`for-each`**, que você viu na aula de laços, o código fica mais curto quando você só precisa **ler** os valores, sem saber a posição:

```java
public class MediaDaTurma {
    public static void main(String[] args) {
        double[] notas = {7.5, 9.0, 6.0, 8.5};
        double soma = 0;
        double maior = notas[0];
        for (double nota : notas) {
            soma += nota;
            if (nota > maior) {
                maior = nota;
            }
        }
        System.out.println("Média: " + soma / notas.length);
        System.out.println("Maior nota: " + maior);
    }
}
```

Saída esperada:

```text
Média: 7.75
Maior nota: 9.0
```

Esse programa combina dois padrões muito comuns:

- **Soma:** `soma` começa em 0 e acumula cada nota. A média é a soma dividida por `notas.length`. Se a turma ganhar mais alunos, o código continua funcionando sem mudanças.
- **Maior valor:** `maior` começa com o primeiro elemento. A cada nota, se ela for maior que a guardada, passa a ser a nova maior.

> [!NOTE]
> No `for-each`, a variável `nota` recebe uma **cópia** de cada valor. Alterar `nota` dentro do laço não muda o array. Para alterar os elementos, use o `for` com índice.

## Arrays de duas dimensões

Um array pode guardar outros arrays. Isso forma uma **matriz**, com linhas e colunas, como uma planilha ou um tabuleiro:

```java
public class Matriz {
    public static void main(String[] args) {
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println(matriz[1][0]);

        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                System.out.print(matriz[linha][coluna] + " ");
            }
            System.out.println();
        }
    }
}
```

Saída esperada:

```text
4
1 2 3 
4 5 6 
```

- `int[][]` se lê "array de arrays de `int`".
- `matriz[1][0]` é a linha 1, coluna 0. Como os índices começam em 0, é a segunda linha, primeira coluna: o valor `4`.
- `matriz.length` é o número de linhas (2), e `matriz[linha].length` é o número de colunas daquela linha (3).
- Para percorrer tudo, use dois laços aninhados: o de fora passa pelas linhas, e o de dentro, pelas colunas.

## A classe utilitária `Arrays`

A biblioteca padrão tem uma classe chamada `Arrays`, com métodos prontos para tarefas comuns. Ela fica no **pacote** `java.util`. Um pacote funciona como uma pasta que agrupa classes relacionadas. Para usar uma classe de outro pacote, você a **importa** com `import`, no topo do arquivo, antes da classe:

```java
import java.util.Arrays;

public class Utilitarios {
    public static void main(String[] args) {
        int[] valores = {3, 1, 2};

        System.out.println(valores);
        System.out.println(Arrays.toString(valores));

        Arrays.sort(valores);
        System.out.println(Arrays.toString(valores));

        int[] copia = Arrays.copyOf(valores, 2);
        System.out.println(Arrays.toString(copia));

        Arrays.fill(valores, 7);
        System.out.println(Arrays.toString(valores));
    }
}
```

Saída esperada (o código da primeira linha será outro no seu computador):

```text
[I@1b6d3586
[3, 1, 2]
[1, 2, 3]
[1, 2]
[7, 7, 7]
```

| Método | O que faz |
|---|---|
| `Arrays.toString(arr)` | Monta um texto legível com os elementos, como `[3, 1, 2]` |
| `Arrays.sort(arr)` | Ordena o próprio array, do menor para o maior |
| `Arrays.copyOf(arr, n)` | Cria um **novo** array com os `n` primeiros elementos |
| `Arrays.fill(arr, valor)` | Preenche todas as posições com o mesmo valor |

> [!TIP]
> `System.out.println(valores)` **não** mostra os elementos. Ele imprime algo como `[I@1b6d3586`: `[I` indica "array de `int`", e o resto é um código de identificação, que varia de computador para computador e não diz nada sobre o conteúdo. Para ver o conteúdo, use `Arrays.toString(valores)`.

Classes do pacote `java.lang`, como `String`, `System`, `Math` e `Integer`, são importadas automaticamente. Por isso você nunca precisou de `import` para usá-las.

## Cuidado: `=` não copia o array

Uma variável de array não guarda os elementos diretamente; ela guarda uma **referência**, como um endereço que indica onde o array está na memória. Por isso, `b = a` não cria um segundo array: as duas variáveis passam a apontar para o **mesmo** array.

```java
import java.util.Arrays;

public class MesmaReferencia {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = a;
        b[0] = 99;
        System.out.println(Arrays.toString(a));

        int[] c = Arrays.copyOf(a, a.length);
        c[0] = 0;
        System.out.println(Arrays.toString(a));
    }
}
```

Saída esperada:

```text
[99, 2, 3]
[99, 2, 3]
```

Mudar `b[0]` também mudou `a[0]`, porque `a` e `b` são dois nomes para o mesmo array. Já `c` é uma cópia de verdade, criada com `Arrays.copyOf`, então alterá-la não afeta `a`. O módulo de Orientação a Objetos explica referências em detalhes.

## Pratique

**1.** Sem executar, diga o que este trecho imprime:

```java
int[] v = {4, 8, 15, 16};
v[2] = v[0] + v[1];
System.out.println(v[2] + " " + v.length);
```

<details>
<summary>Ver resposta</summary>

```text
12 4
```

`v[0] + v[1]` é 4 + 8 = 12, que substitui o 15. O array continua com 4 elementos.

</details>

**2.** O que acontece ao executar este trecho? Como corrigir?

```java
int[] dados = {10, 20, 30};
for (int i = 0; i <= dados.length; i++) {
    System.out.println(dados[i]);
}
```

<details>
<summary>Ver resposta</summary>

Imprime 10, 20 e 30 e depois para com `ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3`. Com `<=`, a última volta usa `i = 3`, que não existe. Troque por `i < dados.length`.

</details>

**3.** Escreva o programa `Temperaturas.java`. Ele tem o array `int[] temperaturas = {22, 25, 19, 30, 27};` e deve mostrar a menor temperatura e quantos dias passaram de 24 graus.

<details>
<summary>Ver uma pista</summary>

Comece `menor` com `temperaturas[0]` e atualize quando encontrar um valor menor. Para contar, crie `int dias = 0;` e some 1 quando a temperatura for maior que 24.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Temperaturas {
    public static void main(String[] args) {
        int[] temperaturas = {22, 25, 19, 30, 27};
        int menor = temperaturas[0];
        int dias = 0;
        for (int t : temperaturas) {
            if (t < menor) {
                menor = t;
            }
            if (t > 24) {
                dias++;
            }
        }
        System.out.println("Menor: " + menor);
        System.out.println("Dias acima de 24: " + dias);
    }
}
```

Saída esperada:

```text
Menor: 19
Dias acima de 24: 3
```

</details>

## Resumo

- Um array guarda vários valores do **mesmo tipo**, com **tamanho fixo**.
- Crie com valores (`{1, 2, 3}`) ou com tamanho (`new int[5]`).
- Os índices começam em **0**. O último é `arr.length - 1`. Um índice fora dos limites lança `ArrayIndexOutOfBoundsException`.
- `length` é um atributo, **sem parênteses**.
- Arrays criados com `new` vêm preenchidos com valores padrão: `0`, `false`, `'\u0000'` ou `null`.
- Use `for` com índice para ler ou alterar posições, e `for-each` para só ler.
- `int[][]` é uma matriz, acessada com `matriz[linha][coluna]`.
- `import java.util.Arrays;` dá acesso a `toString`, `sort`, `copyOf` e `fill`. Imprimir o array direto mostra algo como `[I@1b6d3586`.
- `b = a` faz as duas variáveis apontarem para o mesmo array. Para copiar, use `Arrays.copyOf`.
