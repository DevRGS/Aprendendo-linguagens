# Strings são imutáveis

Textos estão em quase todo programa: nomes, mensagens, e-mails, endereços, respostas digitadas pelo usuário. Você usa `String` desde o primeiro programa, mas até agora só para guardar e juntar textos. Neste módulo, você vai conhecer `String` em profundidade.

Esta primeira aula trata de duas ideias que causam muita confusão no começo: Strings **nunca mudam** depois de criadas, e textos **não se comparam com `==`**.

## O que é uma `String`

Uma `String` é uma **sequência de caracteres**, cada um do tipo `char`. O texto `"Java"` é formado pelos caracteres `'J'`, `'a'`, `'v'` e `'a'`, nessa ordem.

Como você viu no módulo Fundamentos, `String` não é um tipo primitivo: é uma **classe**. Cada texto é um **objeto**, e a variável guarda uma **referência** para ele, como acontece com qualquer objeto. Por ser tão usada, ela tem duas facilidades que outras classes não têm: você cria uma `String` só escrevendo o texto entre aspas, sem `new`, e pode juntá-las com `+`.

## Imutável: depois de criada, nunca muda

Um objeto `String`, depois de criado, **não pode ser alterado**. Não existe nenhum método que troque uma letra ou aumente o texto do próprio objeto. Por isso se diz que `String` é **imutável**.

Mas e métodos como `toUpperCase()`, que deixa o texto em maiúsculas? Eles não alteram a String original: **criam e devolvem uma String nova**. Veja a consequência:

```java
public class Imutavel {
    public static void main(String[] args) {
        String s = "java";
        s.toUpperCase();
        System.out.println(s);

        s = s.toUpperCase();
        System.out.println(s);
    }
}
```

Saída esperada:

```text
java
JAVA
```

Na linha `s.toUpperCase();`, o método criou a String `"JAVA"`, mas ninguém guardou o resultado: ele foi descartado, e `s` continua apontando para `"java"`. Na linha `s = s.toUpperCase();`, o resultado é guardado em `s`. Agora a variável aponta para o objeto novo.

```text
Antes:   s ──► "java"

s = s.toUpperCase();

Depois:  s ──► "JAVA"      "java"  (continua existindo, mas s não aponta mais para ele)
```

Repare que a **variável** mudou de objeto, mas nenhum **objeto** foi alterado. O `"java"` original continua igual; apenas deixou de ser usado.

> [!IMPORTANT]
> Todo método que parece "alterar" uma String (`toUpperCase`, `toLowerCase`, `replace`, `trim`, `substring`...) na verdade **devolve uma String nova**. Para usar o resultado, guarde-o numa variável ou use-o direto, como num `println`.

O mesmo vale para o `+`. Em `nome = nome + " Silva";`, o `+` cria uma String nova com o texto completo, e `nome` passa a apontar para ela.

### Por que ser imutável é bom

Pode parecer uma limitação, mas a imutabilidade traz segurança. Quando você passa uma String para um método, tem a garantia de que ele não vai alterá-la por baixo dos panos. Várias partes do programa podem compartilhar o mesmo texto sem risco. A aula de `StringBuilder` mostra o que fazer quando você realmente precisa de um texto que muda.

## Comparando textos: `equals`, não `==`

Na aula de classes e objetos, você viu que `==` entre objetos compara **referências**: responde se as duas variáveis apontam para o **mesmo objeto**. Como Strings são objetos, a regra vale para elas também. Para comparar o **conteúdo**, use o método `equals`:

```java
public class Comparar {
    public static void main(String[] args) {
        String a = "java";
        String b = new String("java");

        System.out.println(a == b);
        System.out.println(a.equals(b));
    }
}
```

Saída esperada:

```text
false
true
```

- `new String("java")` força a criação de um objeto novo. São dois objetos diferentes com o mesmo texto, então `a == b` é `false`.
- `a.equals(b)` compara o conteúdo, caractere por caractere, e dá `true`.

### Às vezes o `==` parece funcionar

Faça um teste: `"java" == "java"` dá `true`. Isso acontece porque o Java guarda os textos escritos diretamente no código num espaço chamado ***pool* de Strings** e reaproveita o mesmo objeto para literais iguais. As duas aspas acabam apontando para o mesmo objeto.

O problema é que textos que vêm do teclado, de arquivos ou de contas feitas durante a execução são objetos **novos**, fora do pool:

```java
public class PoolDeStrings {
    public static void main(String[] args) {
        String inicio = "ja";
        String montada = inicio + "va";

        System.out.println(montada);
        System.out.println(montada == "java");
        System.out.println(montada.equals("java"));
    }
}
```

Saída esperada:

```text
java
false
true
```

A variável `montada` contém exatamente `java`, mas foi criada durante a execução, juntando dois pedaços. Por isso é um objeto diferente do literal `"java"`, e o `==` responde `false`.

> [!WARNING]
> Um programa que compara Strings com `==` pode funcionar nos seus testes, com textos fixos no código, e falhar quando o texto vier do usuário. Compare **sempre** com `equals`.

## Outras comparações

| Método | O que responde | Exemplo | Resultado |
|---|---|---|---|
| `a.equals(b)` | o conteúdo é igual? | `"Java".equals("java")` | `false` |
| `a.equalsIgnoreCase(b)` | o conteúdo é igual, ignorando maiúsculas e minúsculas? | `"Java".equalsIgnoreCase("JAVA")` | `true` |
| `a.compareTo(b)` | qual vem primeiro na ordem natural? | `"abc".compareTo("abd")` | um número negativo |

O `compareTo` é o mesmo método que você implementou em `Comparable`, na aula de ordenação. Ele devolve um número **negativo** se `a` vem antes de `b`, **zero** se são iguais e **positivo** se `a` vem depois. A ordem é a natural, pelos códigos Unicode: `"Zebra".compareTo("abacate")` é negativo, porque `Z` maiúsculo vem antes de `a` minúsculo.

```java
public class Ordem {
    public static void main(String[] args) {
        System.out.println("abc".compareTo("abd") < 0);
        System.out.println("abc".compareTo("abc"));
        System.out.println("b".compareTo("a") > 0);
    }
}
```

Saída esperada:

```text
true
0
true
```

> [!TIP]
> Se a variável puder ser `null`, escreva o texto fixo primeiro: `"sim".equals(resposta)` devolve `false` quando `resposta` é `null`, enquanto `resposta.equals("sim")` lançaria `NullPointerException`, porque não dá para chamar um método por uma referência `null`.

## Caracteres especiais dentro de textos

Alguns caracteres não podem ser escritos diretamente entre aspas. Para eles, use uma **sequência de escape**: uma barra invertida `\` seguida de um caractere.

| Sequência | Significado |
|---|---|
| `\n` | quebra de linha |
| `\t` | tabulação |
| `\"` | aspa dupla dentro do texto |
| `\\` | uma barra invertida |

```java
public class Escapes {
    public static void main(String[] args) {
        System.out.println("Linha 1\nLinha 2");
        System.out.println("Nome:\tAna");
        System.out.println("Ela disse \"olá\"");
        System.out.println("C:\\Users\\ana");
    }
}
```

Saída esperada:

```text
Linha 1
Linha 2
Nome:	Ana
Ela disse "olá"
C:\Users\ana
```

A barra invertida avisa que o caractere seguinte tem um significado especial. Por isso, para escrever uma barra de verdade, como num caminho de pasta do Windows, são necessárias duas.

## Pratique

**1.** Sem executar, diga o que este trecho imprime:

```java
String nome = "ana";
nome.toUpperCase();
String outro = nome.toUpperCase();
System.out.println(nome + " " + outro);
```

<details>
<summary>Ver resposta</summary>

```text
ana ANA
```

O primeiro `toUpperCase()` foi descartado. O segundo foi guardado em `outro`. A variável `nome` nunca mudou.

</details>

**2.** Quais destas expressões dão `true`, com `String a = "Sim";`?

```java
a.equals("sim")
a.equalsIgnoreCase("SIM")
"Sim".equals(a)
a.compareTo("Sim") == 0
```

<details>
<summary>Ver resposta</summary>

As três últimas. `a.equals("sim")` é `false`, porque `S` maiúsculo e `s` minúsculo são caracteres diferentes.

</details>

**3.** Crie o programa `Senha.java` com uma constante `final String SENHA = "Java2024";` e uma senha montada durante a execução, a partir de uma variável: `String parte = "Java";` e `String digitada = parte + 2024;`. Compare as duas com `equals` e mostre `Acesso liberado` ou `Senha incorreta`. Depois, mostre também o resultado de `digitada == SENHA`.

<details>
<summary>Ver uma pista</summary>

Use um `if` com `digitada.equals(SENHA)`. Como `digitada` é montada durante a execução, ela é um objeto novo, e o `==` deve dar `false`, mesmo com o conteúdo igual. Não declare `parte` como `final`: com duas constantes, o compilador junta o texto antes de o programa rodar, o resultado vai para o pool, e o `==` dá `true`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Senha {
    public static void main(String[] args) {
        final String SENHA = "Java2024";
        String parte = "Java";
        String digitada = parte + 2024;
        if (digitada.equals(SENHA)) {
            System.out.println("Acesso liberado");
        } else {
            System.out.println("Senha incorreta");
        }
        System.out.println(digitada == SENHA);
    }
}
```

Saída esperada:

```text
Acesso liberado
false
```

</details>

## Resumo

- `String` é uma classe; cada texto é um objeto, formado por uma sequência de `char`.
- Strings são **imutáveis**: métodos como `toUpperCase()` devolvem uma String nova. Para usar o resultado, guarde-o: `s = s.toUpperCase();`.
- `==` compara **referências**; `equals` compara o **conteúdo**. Compare textos sempre com `equals`.
- Literais iguais são reaproveitados no *pool* de Strings, por isso `"java" == "java"` pode dar `true`. Textos criados durante a execução são objetos novos.
- `equalsIgnoreCase` ignora maiúsculas e minúsculas; `compareTo` devolve negativo, zero ou positivo.
- Com variáveis que podem ser `null`, escreva o texto fixo primeiro: `"sim".equals(resposta)`.
- Sequências de escape: `\n`, `\t`, `\"` e `\\`.
