# Laços de repetição

Imagine mostrar os números de 1 a 100. Escrever 100 linhas de `println` funcionaria, mas seria cansativo, e mudar para 1 a 1.000 exigiria reescrever tudo. Os **laços** (também chamados de *loops* ou estruturas de repetição) resolvem isso: você escreve o código uma vez e diz quantas vezes, ou até quando, ele deve se repetir.

Nesta aula você vai conhecer os quatro laços do Java (`while`, `for`, `do-while` e `for-each`) e os comandos `break` e `continue`.

## `while`: repetir enquanto a condição for verdadeira

O `while` (enquanto, em inglês) é o laço mais simples. Ele testa uma condição; se for `true`, executa o bloco e volta a testar. Quando a condição fica `false`, o laço termina e o programa segue para a linha seguinte.

```text
while (condição) {
    // repete enquanto a condição for true
}
```

```java
public class Contagem {
    public static void main(String[] args) {
        int contador = 1;
        while (contador <= 3) {
            System.out.println("Volta " + contador);
            contador++;
        }
        System.out.println("Fim");
    }
}
```

Saída esperada:

```text
Volta 1
Volta 2
Volta 3
Fim
```

Cada execução do bloco se chama **iteração** (ou volta). Acompanhe o valor de `contador`:

| Momento | `contador` | `contador <= 3`? | O que acontece |
|---|---|---|---|
| Antes da 1ª volta | 1 | sim | imprime "Volta 1", `contador` vira 2 |
| Antes da 2ª volta | 2 | sim | imprime "Volta 2", `contador` vira 3 |
| Antes da 3ª volta | 3 | sim | imprime "Volta 3", `contador` vira 4 |
| Antes da 4ª volta | 4 | **não** | o laço termina e "Fim" é impresso |

Montar uma tabela assim, chamada de **teste de mesa**, é a melhor forma de entender o que um laço faz. Use essa técnica sempre que um laço não se comportar como você espera.

Se a condição já começar falsa, o bloco **nunca** roda. Com `int contador = 10;`, o programa acima imprimiria só `Fim`.

> [!WARNING]
> Cuidado com o **laço infinito**. Se você esquecer o `contador++`, `contador` fica valendo 1 para sempre, a condição nunca fica falsa e o programa imprime "Volta 1" sem parar. Se isso acontecer, pressione **Ctrl + C** no terminal para interromper o programa.

## `for`: o laço de contagem

Contar de um valor até outro é tão comum que existe um laço próprio para isso. O `for` reúne numa única linha as três partes que, no `while`, ficavam espalhadas:

```text
for (início; condição; passo) {
    // corpo
}
```

```java
public class ContagemFor {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Volta " + i);
        }
    }
}
```

Saída esperada:

```text
Volta 1
Volta 2
Volta 3
```

As três partes, separadas por `;`:

1. **Início** (`int i = 1`): executado **uma única vez**, antes de tudo. Normalmente cria a variável de controle.
2. **Condição** (`i <= 3`): testada **antes de cada volta**. Se for falsa, o laço termina.
3. **Passo** (`i++`): executado **ao fim de cada volta**, antes de testar a condição de novo.

A ordem de execução fica assim: início → condição → corpo → passo → condição → corpo → passo → ... até a condição ser falsa.

O nome `i` é uma convenção (de "índice"), mas você pode usar qualquer nome. Mudando as três partes, você conta de vários jeitos:

```java
public class Variacoes {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 10; i >= 1; i -= 3) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 2; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
```

Saída esperada:

```text
0 1 2 3 4 
10 7 4 1 
2 4 6 8 10 
```

1. De 0 até 4: `i < 5` para antes do 5. Esse formato, começando em 0, é muito usado com arrays, como você verá na próxima aula.
2. Contagem regressiva de 3 em 3: começa em 10 e subtrai 3 a cada volta.
3. Só os pares: começa em 2 e soma 2 a cada volta.

### A variável do `for` só existe dentro dele

Uma variável criada no início do `for` só pode ser usada dentro do laço. Depois da `}`, ela deixa de existir:

```java
public class Escopo {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            System.out.println(i);
        }
        System.out.println(i);
    }
}
```

```text
Escopo.java:6: error: cannot find symbol
        System.out.println(i);
                           ^
  symbol:   variable i
  location: class Escopo
1 error
```

A mensagem `cannot find symbol` ("símbolo não encontrado") significa que o compilador não conhece nenhuma variável chamada `i` naquele ponto. O trecho do código onde uma variável existe se chama **escopo**. Em Java, o escopo de uma variável vai da declaração até a `}` que fecha o bloco onde ela foi criada.

## Acumulando valores

Um uso muito comum de laços é **acumular** um resultado: somar valores, contar ocorrências, montar um texto. O padrão é sempre o mesmo: crie a variável acumuladora **antes** do laço, atualize-a **dentro** dele e use o resultado **depois**.

```java
public class Soma {
    public static void main(String[] args) {
        int soma = 0;
        for (int i = 1; i <= 3; i++) {
            soma += i;
        }
        System.out.println(soma);
    }
}
```

Saída esperada:

```text
6
```

`soma` começa em 0 e recebe 1, depois 2, depois 3: 0 + 1 + 2 + 3 = 6. Se o `println` estivesse **dentro** do laço, ele seria executado a cada volta e mostraria 1, 3 e 6. E se `int soma = 0;` estivesse dentro do laço, a variável seria recriada com 0 a cada volta e, além disso, deixaria de existir depois da `}`: o `println(soma)` daria o erro `cannot find symbol`, que você viu na seção sobre escopo.

## `do-while`: executar pelo menos uma vez

O `do-while` (faça... enquanto) testa a condição **depois** de cada volta. Por isso, o corpo é executado **pelo menos uma vez**, mesmo que a condição comece falsa:

```java
public class PeloMenosUmaVez {
    public static void main(String[] args) {
        int n = 10;
        do {
            System.out.println("Rodou com n = " + n);
            n++;
        } while (n < 5);
    }
}
```

Saída esperada:

```text
Rodou com n = 10
```

`n < 5` é falso desde o início, mas o corpo roda uma vez antes do primeiro teste. Repare no `;` depois do `while (...)`: no `do-while` ele é obrigatório.

O `do-while` é útil quando a primeira execução precisa acontecer antes de haver algo para testar. O exemplo clássico é um menu: mostre as opções, leia a escolha do usuário e repita **enquanto** ele não escolher "sair". Você vai ler dados do teclado no módulo Strings e Entrada.

## `for-each`: percorrer todos os elementos

O `for-each` (para cada), também chamado de **for aprimorado**, percorre todos os elementos de um **array** ou de uma **coleção**, um por vez, sem precisar de contador. Arrays são o assunto da próxima aula; por enquanto, saiba que `{7, 9, 10}` é um array com três números.

```java
public class Notas {
    public static void main(String[] args) {
        int[] notas = {7, 9, 10};
        for (int nota : notas) {
            System.out.println(nota);
        }
    }
}
```

Saída esperada:

```text
7
9
10
```

Leia `for (int nota : notas)` como "para cada `nota` em `notas`". A cada volta, `nota` recebe o próximo elemento.

## `break` e `continue`

Dois comandos mudam o fluxo de um laço:

- `break` **encerra** o laço imediatamente. O programa continua na linha seguinte ao laço.
- `continue` **pula o resto da volta atual** e vai direto para a próxima. No `for`, o passo (`i++`) ainda é executado. Num `while`, cuidado: se o `contador++` estiver depois do `continue`, ele é pulado, e o laço pode ficar infinito.

```java
public class BreakContinue {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            if (i == 1) {
                continue;
            }
            if (i == 3) {
                break;
            }
            System.out.print(i);
        }
        System.out.println();
    }
}
```

Saída esperada:

```text
02
```

| `i` | O que acontece |
|---|---|
| 0 | nenhum `if` é verdadeiro; imprime `0` |
| 1 | `continue`: pula o `print` e vai para `i = 2` |
| 2 | nenhum `if` é verdadeiro; imprime `2` |
| 3 | `break`: o laço termina; 3 e 4 nunca são impressos |

## Laços dentro de laços

Um laço pode ficar dentro de outro. Para **cada** volta do laço de fora, o laço de dentro faz **todas** as suas voltas. A tabuada é um bom exemplo:

```java
public class Tabuada {
    public static void main(String[] args) {
        for (int linha = 1; linha <= 3; linha++) {
            for (int coluna = 1; coluna <= 3; coluna++) {
                System.out.print(linha * coluna + "\t");
            }
            System.out.println();
        }
    }
}
```

Saída esperada:

```text
1	2	3	
2	4	6	
3	6	9	
```

O `"\t"` é um caractere de **tabulação**, que alinha os números em colunas. O laço de dentro imprime uma linha inteira com `print`; o `println()` vazio, no laço de fora, pula para a próxima linha.

## Qual laço usar

| Situação | Laço |
|---|---|
| Você sabe quantas vezes vai repetir, ou está contando | `for` |
| Repetir enquanto algo for verdade, sem saber quantas vezes | `while` |
| O corpo precisa rodar pelo menos uma vez | `do-while` |
| Percorrer todos os elementos de um array ou coleção | `for-each` |

## Pratique

**1.** Sem executar, diga o que este trecho imprime:

```java
for (int i = 5; i > 0; i -= 2) {
    System.out.print(i + " ");
}
```

<details>
<summary>Ver resposta</summary>

```text
5 3 1 
```

`i` começa em 5 e diminui de 2 em 2. Quando chega a -1, a condição `i > 0` fica falsa.

</details>

**2.** Este programa deveria imprimir de 1 a 5, mas nunca termina. Qual é o problema?

```java
int n = 1;
while (n <= 5) {
    System.out.println(n);
}
```

<details>
<summary>Ver resposta</summary>

Falta atualizar `n` dentro do laço. Como `n` fica sempre valendo 1, a condição nunca fica falsa. Acrescente `n++;` depois do `println`.

</details>

**3.** Quantas vezes "Oi" é impresso?

```java
for (int a = 0; a < 3; a++) {
    for (int b = 0; b < 4; b++) {
        System.out.println("Oi");
    }
}
```

<details>
<summary>Ver resposta</summary>

12 vezes. O laço de fora dá 3 voltas e, em cada uma, o de dentro dá 4.

</details>

**4.** Escreva o programa `SomaPares.java`, que soma os números pares de 1 a 100 e mostra o resultado. Para conferir: a soma é 2550.

<details>
<summary>Ver uma pista</summary>

Crie `int soma = 0;` antes do laço. Você pode usar um `for` de 2 em 2 começando em 2, ou percorrer de 1 a 100 e somar só quando `i % 2 == 0`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class SomaPares {
    public static void main(String[] args) {
        int soma = 0;
        for (int i = 2; i <= 100; i += 2) {
            soma += i;
        }
        System.out.println("Soma dos pares: " + soma);
    }
}
```

Saída esperada:

```text
Soma dos pares: 2550
```

</details>

## Resumo

- `while` testa a condição **antes** de cada volta; pode nunca executar.
- `for (início; condição; passo)` é ideal para contar. A variável criada no início só existe dentro do laço.
- `do-while` testa **depois** de cada volta, então executa **pelo menos uma vez**.
- `for-each` (`for (tipo item : colecao)`) percorre todos os elementos de um array ou coleção.
- `break` encerra o laço; `continue` pula para a próxima volta.
- Para acumular, crie a variável antes do laço, atualize dentro e use depois.
- Um laço cuja condição nunca fica falsa é **infinito**. Ctrl + C interrompe o programa.
