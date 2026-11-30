# Operadores

Guardar valores é só o começo. Programas também precisam **calcular** (somar o total de uma compra), **comparar** (a nota é maior que 6?) e **combinar condições** (a pessoa é maior de idade **e** tem ingresso?). Para isso existem os **operadores**: símbolos que fazem uma operação com um ou mais valores e produzem um resultado.

## Operadores aritméticos

São os operadores das contas:

| Operador | Operação | Exemplo | Resultado |
|---|---|---|---|
| `+` | soma | `7 + 2` | `9` |
| `-` | subtração | `7 - 2` | `5` |
| `*` | multiplicação | `7 * 2` | `14` |
| `/` | divisão | `7 / 2` | `3` (!) |
| `%` | resto da divisão | `7 % 2` | `1` |

```java
public class Contas {
    public static void main(String[] args) {
        int a = 7;
        int b = 2;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);
        System.out.println(7.0 / 2);
    }
}
```

Saída esperada:

```text
9
5
14
3
1
3.5
```

### Divisão entre inteiros

Quando os **dois** lados da divisão são inteiros, o resultado também é inteiro: a parte decimal é **descartada**, sem arredondar. Por isso `7 / 2` é `3`, e `1 / 2` é `0`. Basta um dos lados ter casas decimais para a conta ser feita com casas decimais: `7.0 / 2` é `3.5`.

> [!WARNING]
> Esse é um dos erros mais comuns em Java. Se uma conta com divisão está dando um resultado "redondo" demais, confira se os dois lados são `int`. A aula anterior mostrou como corrigir com um cast: `(double) soma / quantidade`.

### O operador `%` (resto)

O `%` devolve o **resto** da divisão inteira. Lembre da conta armada da escola: 7 dividido por 2 dá 3 e sobra 1. O `%` devolve esse 1. Ele aparece muito em programas:

- **Par ou ímpar:** um número é par quando `numero % 2` é `0`.
- **Último dígito:** `1234 % 10` é `4`.
- **Repetir em ciclos:** para valores não negativos, `dia % 7` sempre fica entre 0 e 6, útil para dias da semana. Com negativos, o resto pode ser negativo, porque segue o sinal do número da esquerda: `-1 % 7` é `-1`.

### Divisão por zero

Dividir um **inteiro** por zero interrompe o programa com a exceção `ArithmeticException: / by zero`. Com números `double`, o resultado é um valor especial: `10.0 / 0` dá `Infinity`. Os dois casos compilam; o problema só aparece ao executar.

### Ordem das operações

Como na matemática, `*`, `/` e `%` são calculados antes de `+` e `-`. Use parênteses para mudar a ordem:

```java
public class Ordem {
    public static void main(String[] args) {
        System.out.println(2 + 3 * 4);
        System.out.println((2 + 3) * 4);
        System.out.println(10 - 4 - 3);
    }
}
```

Saída esperada:

```text
14
20
3
```

Na primeira linha, `3 * 4` é calculado primeiro (12) e depois somado a 2. Na segunda, os parênteses fazem a soma acontecer antes. Na terceira, operadores de mesma prioridade são calculados da esquerda para a direita: `10 - 4` dá 6, e `6 - 3` dá 3.

> [!TIP]
> Na dúvida, use parênteses. Eles não deixam o programa mais lento e tornam a intenção clara para quem lê.

## Incremento e decremento

Somar ou subtrair 1 de uma variável é tão comum que existem atalhos:

- `i++` soma 1 a `i`. É o mesmo que `i = i + 1`.
- `i--` subtrai 1 de `i`. É o mesmo que `i = i - 1`.

Quando o `++` aparece sozinho numa linha, tanto faz escrever `i++` ou `++i`: os dois somam 1. A diferença só aparece quando o incremento está **dentro** de outra expressão, como num `println`:

- `i++` (**pós**-incremento): usa o valor atual de `i` e **depois** soma 1.
- `++i` (**pré**-incremento): soma 1 **antes** e usa o valor novo.

```java
public class Incremento {
    public static void main(String[] args) {
        int i = 5;
        System.out.println(i++);
        System.out.println(i);
        System.out.println(++i);
    }
}
```

Saída esperada:

```text
5
6
7
```

Acompanhe linha por linha:

1. `println(i++)` imprime o valor atual, `5`. Só depois `i` passa a valer 6.
2. `println(i)` confirma que `i` agora vale `6`.
3. `println(++i)` primeiro soma 1 (`i` vira 7) e depois imprime `7`.

O `--` funciona do mesmo jeito, subtraindo 1.

> [!TIP]
> Misturar `i++` e `++i` na mesma expressão deixa o código difícil de ler. No dia a dia, use `i++` numa linha própria, ou dentro de um `for`, como você verá na aula de laços.

## Atribuição composta

Outro atalho comum é atualizar uma variável a partir do próprio valor:

| Forma curta | Equivale a |
|---|---|
| `x += 3` | `x = x + 3` |
| `x -= 3` | `x = x - 3` |
| `x *= 3` | `x = x * 3` |
| `x /= 3` | `x = x / 3` |
| `x %= 3` | `x = x % 3` |

```java
public class Saldo {
    public static void main(String[] args) {
        double saldo = 100;
        saldo += 50;
        saldo -= 30;
        saldo *= 2;
        System.out.println(saldo);

        String frase = "Olá";
        frase += ", mundo";
        System.out.println(frase);
    }
}
```

Saída esperada:

```text
240.0
Olá, mundo
```

O saldo começa em 100, vai a 150, depois a 120 e termina em 240. O `+=` também funciona com textos: ele junta o novo texto ao final.

> [!NOTE]
> A atribuição composta já inclui um cast escondido. Com `int x = 10;`, a linha `x += 2.5;` compila e deixa `x` valendo `12`, porque o resultado `12.5` é convertido de volta para `int` (truncado). Já `x = x + 2.5;` **não** compila, porque o resultado da conta é `double` e o compilador exige um cast explícito para guardá-lo num `int`.

## Operadores relacionais (comparação)

Comparam dois valores e **sempre** produzem um `boolean`: `true` (verdadeiro) ou `false` (falso).

| Operador | Pergunta | Exemplo com `idade = 20` | Resultado |
|---|---|---|---|
| `==` | é igual a? | `idade == 18` | `false` |
| `!=` | é diferente de? | `idade != 18` | `true` |
| `>` | é maior que? | `idade > 18` | `true` |
| `<` | é menor que? | `idade < 18` | `false` |
| `>=` | é maior ou igual a? | `idade >= 20` | `true` |
| `<=` | é menor ou igual a? | `idade <= 19` | `false` |

```java
public class Comparacoes {
    public static void main(String[] args) {
        int idade = 20;
        boolean maior = idade >= 18;
        System.out.println(maior);
        System.out.println(idade == 18);
        System.out.println(idade != 18);
    }
}
```

Saída esperada:

```text
true
false
true
```

O resultado de uma comparação pode ser guardado numa variável `boolean`, como em `maior`, ou usado direto. Na próxima aula, você vai usar comparações para o programa tomar decisões.

> [!IMPORTANT]
> Não confunda `=` com `==`. Um sinal só (`=`) **guarda** um valor numa variável. Dois sinais (`==`) **comparam** dois valores. Para comparar textos (`String`), não use `==`: use `.equals()`, como o módulo Strings e Entrada explica.

## Operadores lógicos

Servem para combinar valores `boolean`, geralmente resultados de comparações.

| Operador | Nome | Resultado é `true` quando... |
|---|---|---|
| `&&` | E | **os dois** lados são `true` |
| `\|\|` | OU | **pelo menos um** dos lados é `true` |
| `!` | NÃO | o valor é `false` (ele inverte) |

```java
public class Logicos {
    public static void main(String[] args) {
        int idade = 20;
        boolean temIngresso = false;

        System.out.println(idade >= 18 && temIngresso);
        System.out.println(idade >= 18 || temIngresso);
        System.out.println(!temIngresso);
    }
}
```

Saída esperada:

```text
false
true
true
```

1. `idade >= 18 && temIngresso`: a pessoa é maior de idade, mas não tem ingresso. Com E, os dois precisam ser verdadeiros, então o resultado é `false`.
2. `idade >= 18 || temIngresso`: com OU, basta um ser verdadeiro, então o resultado é `true`.
3. `!temIngresso`: inverte `false` para `true`.

### Curto-circuito

Os operadores `&&` e `||` param de avaliar assim que o resultado está decidido:

- Com `&&`, se o lado **esquerdo** for `false`, o resultado já é `false`, e o lado **direito nem é avaliado**.
- Com `||`, se o lado **esquerdo** for `true`, o resultado já é `true`, e o lado **direito nem é avaliado**.

Esse comportamento se chama **curto-circuito** e é usado para proteger o lado direito. Veja um caso com `null`. Uma variável `String` pode valer `null`, que significa "não há nenhum texto aqui". Chamar um método, como `length()`, numa variável `null` interrompe o programa com `NullPointerException`. O curto-circuito evita isso:

```java
public class CurtoCircuito {
    public static void main(String[] args) {
        String nome = null;
        if (nome != null && nome.length() > 3) {
            System.out.println("Nome longo");
        }
        System.out.println("Fim");
    }
}
```

Saída esperada:

```text
Fim
```

Como `nome != null` é `false`, o `&&` não avalia `nome.length()`, e nada quebra. O `if`, que você vai estudar na próxima aula, só executa o bloco entre chaves quando a condição é verdadeira.

> [!WARNING]
> Os operadores `&` e `|` também funcionam com `boolean`, mas **sem** curto-circuito: eles avaliam os dois lados sempre. Se você trocar `&&` por `&` no exemplo acima, o `nome.length()` será executado mesmo com `nome` valendo `null`, e o programa vai parar com `NullPointerException`. Use `&&` e `||` em condições.

## Operador ternário

O operador ternário escolhe entre dois valores conforme uma condição. Ele tem três partes, por isso o nome:

```text
condição ? valor se verdadeira : valor se falsa
```

```java
public class Ternario {
    public static void main(String[] args) {
        int nota = 75;
        String situacao = (nota >= 60) ? "Aprovado" : "Reprovado";
        System.out.println(situacao);
    }
}
```

Saída esperada:

```text
Aprovado
```

Leia como uma pergunta: "a nota é maior ou igual a 60? Se sim, `"Aprovado"`; se não, `"Reprovado"`". O ternário é útil para escolhas simples. Para decisões com várias etapas, prefira o `if`, da próxima aula.

## Concatenação com `+`

Você já viu que o `+` junta textos. A regra exata é: quando **um dos lados** do `+` é uma `String`, o resultado é uma `String`. E, como os outros operadores de mesma prioridade, o `+` é avaliado **da esquerda para a direita**, um par de cada vez:

```java
public class Concatenacao {
    public static void main(String[] args) {
        System.out.println(1 + 2 + "3");
        System.out.println("1" + 2 + 3);
        System.out.println("Total: " + 1 + 2);
        System.out.println("Total: " + (1 + 2));
    }
}
```

Saída esperada:

```text
33
123
Total: 12
Total: 3
```

1. `1 + 2 + "3"`: primeiro `1 + 2` (dois números) dá `3`; depois `3 + "3"` junta e dá `"33"`.
2. `"1" + 2 + 3`: `"1" + 2` já é texto (`"12"`); depois `"12" + 3` dá `"123"`.
3. `"Total: " + 1 + 2`: o mesmo caso do item 2; o resultado é `"Total: 12"`, provavelmente não o que se queria.
4. `"Total: " + (1 + 2)`: os parênteses fazem a soma acontecer primeiro.

## Pratique

**1.** Sem executar, diga o resultado de cada expressão: `17 / 5`, `17 % 5`, `17.0 / 5`, `2 + 6 / 2`, `(2 + 6) / 2`.

<details>
<summary>Ver resposta</summary>

`3`, `2`, `3.4`, `5` e `4`. Na quarta, a divisão `6 / 2` acontece antes da soma.

</details>

**2.** O que este trecho imprime?

```java
int x = 10;
x += 5;
x--;
System.out.println(x % 4 == 2);
```

<details>
<summary>Ver resposta</summary>

```text
true
```

`x` vai a 15 e depois a 14. `14 % 4` é `2`, e `2 == 2` é `true`.

</details>

**3.** Escreva uma expressão que seja `true` quando um número `n` estiver entre 1 e 10, incluindo os dois.

<details>
<summary>Ver resposta</summary>

`n >= 1 && n <= 10`. Em Java não dá para escrever `1 <= n <= 10`, como na matemática: cada comparação produz um `boolean`, e não se compara um `boolean` com um número.

</details>

**4.** Crie o programa `ParOuImpar.java` com uma variável `int numero = 7;`. Usando `%` e o operador ternário, mostre `7 é ímpar`. Teste também com `numero = 10`, que deve mostrar `10 é par`.

<details>
<summary>Ver uma pista</summary>

Um número é par quando `numero % 2 == 0`. Use essa condição no ternário para escolher entre `"par"` e `"ímpar"`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class ParOuImpar {
    public static void main(String[] args) {
        int numero = 7;
        String tipo = (numero % 2 == 0) ? "par" : "ímpar";
        System.out.println(numero + " é " + tipo);
    }
}
```

Saída esperada:

```text
7 é ímpar
```

</details>

## Resumo

- Aritméticos: `+`, `-`, `*`, `/` e `%` (resto). `*`, `/` e `%` vêm antes de `+` e `-`; use parênteses para mudar a ordem.
- Divisão entre dois inteiros **descarta a parte decimal**: `7 / 2` é `3`.
- `i++` usa o valor e depois incrementa; `++i` incrementa e depois usa. Sozinhos numa linha, fazem o mesmo.
- `x += 3` é um atalho para `x = x + 3` e já inclui um cast.
- Relacionais (`==`, `!=`, `>`, `<`, `>=`, `<=`) sempre produzem `boolean`. `=` guarda; `==` compara.
- Lógicos: `&&` (E), `||` (OU) e `!` (NÃO). `&&` e `||` fazem **curto-circuito**; `&` e `|` avaliam os dois lados sempre.
- Ternário: `condição ? seVerdadeira : seFalsa`.
- Com uma `String` num dos lados, o `+` junta textos, da esquerda para a direita.
