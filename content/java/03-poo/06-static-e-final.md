# static e final

Desde o primeiro programa, você escreve `public static void main`. Também usou `Math.round(...)` e `Integer.parseInt(...)` sem nunca criar um objeto `Math` ou `Integer`. Nesta aula você vai entender o que a palavra `static` significa e conhecer o `final`, que impede mudanças em variáveis, métodos e classes.

## `static`: da classe, não do objeto

Até aqui, cada objeto tinha os **próprios** atributos: o nome da Ana é um, o do Caio é outro. Esses são **atributos de instância**, porque cada instância tem o seu.

Às vezes, você precisa de uma informação que pertence à **classe como um todo**, e não a cada objeto. Por exemplo: quantas pessoas já foram cadastradas? Essa contagem não é da Ana nem do Caio; é do cadastro inteiro.

Um atributo `static` existe **uma única vez**, na classe, e é compartilhado por todos os objetos. Pense num mural de avisos numa sala de aula: cada aluno tem o seu caderno (atributo de instância), mas o mural é um só para a turma inteira (atributo `static`). Se alguém escreve no mural, todos veem.

```java
public class Contagem {
    public static void main(String[] args) {
        Contador a = new Contador();
        Contador b = new Contador();
        Contador c = new Contador();
        System.out.println("Total: " + Contador.total);
        System.out.println("id de b: " + b.id);
        System.out.println("id de c: " + c.id);
    }
}

class Contador {
    static int total = 0;
    int id;

    Contador() {
        total++;
        id = total;
    }
}
```

Saída esperada:

```text
Total: 3
id de b: 2
id de c: 3
```

Acompanhe:

1. Quando `a` é criado, `total` passa de 0 para 1, e `a.id` recebe 1.
2. Quando `b` é criado, o **mesmo** `total` passa a 2, e `b.id` recebe 2.
3. Quando `c` é criado, `total` passa a 3, e `c.id` recebe 3.

Existe um só `total`, mas três `id`, um em cada objeto. Repare também que o `total` é acessado pelo **nome da classe**: `Contador.total`. Essa é a forma recomendada, porque deixa claro que o atributo é da classe.

```text
Classe Contador:   total = 3     (um só, compartilhado)

Objeto a:  id = 1
Objeto b:  id = 2
Objeto c:  id = 3
```

### Métodos `static`

Um método `static` também pertence à classe e é chamado pelo **nome dela**, sem precisar criar objeto. Você já usou alguns, como `Math.round(9.99)` e `Integer.parseInt("42")`. Outros exemplos da classe `Math`:

- `Math.max(3, 7)` devolve o maior de dois números.
- `Math.sqrt(16)` devolve a raiz quadrada.

Métodos `static` são ideais para operações que **não dependem de um objeto específico**: elas recebem tudo o que precisam pelos parâmetros e devolvem um resultado.

### Por que o `main` é `static`

Quando você executa um programa, ainda não existe nenhum objeto. A JVM precisa de um ponto de partida que possa ser chamado direto pela classe, sem `new`. Por isso o `main` é `static`.

Isso também explica uma coisa útil: você pode criar métodos auxiliares `static` na própria classe do `main` e chamá-los diretamente, sem objeto:

```java
public class Auxiliares {
    public static void main(String[] args) {
        System.out.println(dobro(21));
        System.out.println(ehPar(7));
        mostrarLinha(5);
    }

    static int dobro(int n) {
        return n * 2;
    }

    static boolean ehPar(int n) {
        return n % 2 == 0;
    }

    static void mostrarLinha(int tamanho) {
        for (int i = 0; i < tamanho; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}
```

Saída esperada:

```text
42
false
-----
```

Dividir o programa em métodos pequenos, cada um com um nome que explica o que faz, deixa o `main` mais curto e fácil de ler.

### O que um método `static` não pode fazer

Um método `static` não tem `this`, porque não é chamado por nenhum objeto. Portanto, ele não pode usar **diretamente** atributos e métodos de instância: de qual objeto ele leria o `id`?

```java
public class Contexto {
    int id = 5;

    public static void main(String[] args) {
        System.out.println(id);
    }
}
```

```text
Contexto.java:5: error: non-static variable id cannot be referenced from a static context
        System.out.println(id);
                           ^
1 error
```

A mensagem diz: "a variável não `static` `id` não pode ser usada a partir de um contexto `static`". O mesmo erro aparece, com `non-static method`, se você tentar chamar um método de instância direto do `main`.

Há duas correções, conforme o caso:

- Se a informação é de cada objeto, crie um objeto e acesse por ele: `Contexto c = new Contexto(); System.out.println(c.id);`.
- Se a informação é da classe, marque o atributo ou o método também como `static`.

> [!CAUTION]
> Não marque tudo como `static` só para o erro sumir. Atributos `static` são compartilhados por todos os objetos. Se `nome` fosse `static` na classe `Pessoa`, todas as pessoas teriam o mesmo nome, e mudar o nome de uma mudaria o de todas.

## `final`: não muda mais

A palavra `final` impede mudanças. O que exatamente ela impede depende de onde aparece:

| Onde | O que `final` impede |
|---|---|
| Variável ou atributo | receber outro valor depois do primeiro |
| Método | ser sobrescrito por subclasses |
| Classe | ser estendida |

### Variáveis e atributos `final`

Você já viu `final` em variáveis locais no módulo Fundamentos: depois de receber um valor, a variável não pode receber outro.

Um **atributo** `final` precisa receber valor **na declaração ou no construtor**. Depois disso, fica fixo durante toda a vida do objeto. É uma ótima forma de garantir que um dado, como o código de um produto, nunca mude:

```java
public class Produtos {
    public static void main(String[] args) {
        Produto p = new Produto("A-001", "Caneta");
        System.out.println(p.codigo + " " + p.nome);
    }
}

class Produto {
    final String codigo;
    String nome;

    Produto(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }
}
```

Saída esperada:

```text
A-001 Caneta
```

Se um construtor esquecer de atribuir um atributo `final`, o código não compila: o `javac` acusa `variable codigo might not have been initialized`. E, fora do construtor, uma linha como `p.codigo = "B-002";` também não compila: `cannot assign a value to final variable codigo`.

### `final` trava a referência, não o objeto

Numa variável de objeto (ou de array), `final` impede que ela aponte para **outro** objeto. Mas o objeto apontado continua podendo ser alterado:

```java
import java.util.Arrays;

public class ReferenciaFinal {
    public static void main(String[] args) {
        final int[] numeros = {1, 2, 3};
        numeros[0] = 10;
        System.out.println(Arrays.toString(numeros));
    }
}
```

Saída esperada:

```text
[10, 2, 3]
```

Mudar `numeros[0]` é permitido, porque altera o **conteúdo** do array. Já `numeros = new int[3];` não compila, porque tentaria trocar a referência guardada na variável. Pense numa coleira com plaquinha: `final` prende a coleira ao mesmo cachorro, mas o cachorro ainda pode crescer, engordar ou mudar o corte de pelo.

### Métodos e classes `final`

- Um método `final` não pode ser sobrescrito. Se uma subclasse tentar, o `javac` acusa `overridden method is final`. Use quando o comportamento de um método é essencial e não deve ser alterado por subclasses.
- Uma classe `final` não pode ser estendida. Tentar `class Real extends Moeda`, com `final class Moeda`, gera `cannot inherit from final Moeda`. A classe `String` da biblioteca padrão é `final`: ninguém consegue criar uma subclasse de `String` e mudar seu funcionamento.

## Constantes: `static final`

Juntando as duas palavras, `static final` cria uma **constante da classe**: um valor único, compartilhado e que nunca muda. Por convenção, o nome fica em **letras maiúsculas**, com `_` entre as palavras:

```java
public class Constantes {
    public static void main(String[] args) {
        System.out.println(Config.MAX_TENTATIVAS);
        System.out.println(Config.NOME_DO_APP);
        System.out.println(Math.PI);
    }
}

class Config {
    static final int MAX_TENTATIVAS = 3;
    static final String NOME_DO_APP = "Central";
}
```

Saída esperada:

```text
3
Central
3.141592653589793
```

Constantes evitam "números mágicos" espalhados pelo código. Em vez de escrever `3` em vários lugares, sem explicar o que significa, você escreve `Config.MAX_TENTATIVAS`, e, se o limite mudar, altera um lugar só. A própria biblioteca padrão faz isso: `Math.PI` é uma constante `static final` da classe `Math`.

## Pratique

**1.** Sem executar, diga o que este programa mostra:

```java
public class Teste {
    public static void main(String[] args) {
        Placar a = new Placar();
        Placar b = new Placar();
        a.marcar();
        a.marcar();
        b.marcar();
        System.out.println(a.meusPontos + " " + b.meusPontos + " " + Placar.totalDePontos);
    }
}

class Placar {
    static int totalDePontos = 0;
    int meusPontos = 0;

    void marcar() {
        meusPontos++;
        totalDePontos++;
    }
}
```

<details>
<summary>Ver resposta</summary>

```text
2 1 3
```

Cada placar tem o seu `meusPontos`, mas `totalDePontos` é um só, compartilhado pelos dois.

</details>

**2.** Associe cada uso de `final` ao que ele impede: (a) `final double TAXA = 0.1;` (b) `final void calcular()` (c) `final class Moeda`.

<details>
<summary>Ver resposta</summary>

(a) A variável não pode receber outro valor. (b) O método não pode ser sobrescrito. (c) A classe não pode ser estendida.

</details>

**3.** Crie o programa `Conversor.java` com uma constante `static final double COTACAO_DOLAR = 5.0;` e um método `static double paraReais(double dolares)`. No `main`, converta 20 dólares e mostre:

```text
20.0 dólares = 100.0 reais
```

<details>
<summary>Ver uma pista</summary>

Coloque a constante e o método dentro da própria classe `Conversor`, fora do `main`. Como os dois são `static`, o `main` pode usá-los diretamente.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Conversor {
    static final double COTACAO_DOLAR = 5.0;

    public static void main(String[] args) {
        double dolares = 20;
        System.out.println(dolares + " dólares = " + paraReais(dolares) + " reais");
    }

    static double paraReais(double dolares) {
        return dolares * COTACAO_DOLAR;
    }
}
```

Saída esperada:

```text
20.0 dólares = 100.0 reais
```

</details>

## Resumo

- Um membro `static` pertence à **classe**, não a cada objeto. Atributos `static` são compartilhados e acessados pelo nome da classe, como `Contador.total`.
- Métodos `static` são chamados sem objeto, como `Math.max(3, 7)`. O `main` é `static` porque a JVM o chama antes de existir qualquer objeto.
- Métodos `static` não têm `this` e não usam diretamente atributos e métodos de instância: `non-static variable ... cannot be referenced from a static context`.
- `final` impede: numa variável, receber outro valor; num método, ser sobrescrito; numa classe, ser estendida.
- Um atributo `final` recebe valor na declaração ou no construtor. Em variáveis de objeto, `final` trava a referência, não o conteúdo.
- `static final` cria constantes, escritas em maiúsculas: `MAX_TENTATIVAS`, `Math.PI`.
