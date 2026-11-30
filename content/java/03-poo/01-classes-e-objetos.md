# Classes e objetos

Até aqui, todo o código ficou dentro do `main`, e cada informação morava numa variável solta. Isso funciona para programas pequenos, mas complica rápido. Imagine um cadastro de alunos: para cada aluno você teria `nome1`, `idade1`, `nota1`, depois `nome2`, `idade2`, `nota2`... e nada no código diz que `nome1` e `nota1` pertencem à mesma pessoa.

A **orientação a objetos** organiza o programa em torno das "coisas" que ele manipula: alunos, produtos, contas bancárias. Cada coisa junta seus **dados** e as **ações** que sabe fazer. Nesta aula você vai criar suas primeiras classes e objetos e aprender a escrever **métodos**, as ações de um objeto.

## Classe e objeto

- Uma **classe** é um molde. Ela descreve quais dados (**atributos**) e quais ações (**métodos**) um tipo de coisa tem.
- Um **objeto** é uma coisa concreta, criada a partir do molde. Cada objeto guarda os **próprios valores**.

Pense na planta de uma casa. A planta (a classe) diz que toda casa tem uma cor e um número de quartos. Com a mesma planta, você constrói várias casas (os objetos): uma azul com 2 quartos, outra amarela com 3. Pintar uma casa não muda a cor da outra.

Outro nome para objeto é **instância**: "criar um objeto da classe `Pessoa`" e "instanciar `Pessoa`" querem dizer a mesma coisa.

## Sua primeira classe

Crie o arquivo `Cadastro.java`:

```java
public class Cadastro {
    public static void main(String[] args) {
        Pessoa ana = new Pessoa();
        ana.nome = "Ana";
        ana.idade = 30;

        Pessoa caio = new Pessoa();
        caio.nome = "Caio";

        System.out.println(ana.nome + ", " + ana.idade);
        System.out.println(caio.nome + ", " + caio.idade);
    }
}

class Pessoa {
    String nome;
    int idade;
}
```

Execute com `java Cadastro.java`. Saída esperada:

```text
Ana, 30
Caio, 0
```

Vamos por partes, começando pelo fim do arquivo.

### A classe `Pessoa`

```java
class Pessoa {
    String nome;
    int idade;
}
```

Esta classe declara dois **atributos**: `nome` e `idade`. Atributos são variáveis que pertencem ao objeto. Cada pessoa criada a partir deste molde terá o seu próprio `nome` e a sua própria `idade`. Os atributos ficam **dentro da classe**, mas **fora de qualquer método**.

### Criando objetos com `new`

```java
Pessoa ana = new Pessoa();
```

Esta linha faz três coisas:

1. `Pessoa ana` declara uma variável chamada `ana`, do tipo `Pessoa`. Toda classe que você cria vira um novo tipo, como `int` ou `String`.
2. `new Pessoa()` cria um objeto novo na memória, a partir do molde `Pessoa`.
3. O `=` guarda na variável `ana` uma **referência** para esse objeto: um "endereço" que diz onde ele está.

### Acessando atributos com o ponto

```java
ana.nome = "Ana";
```

O ponto (`.`) acessa algo **daquele objeto**. `ana.nome` é o atributo `nome` do objeto guardado em `ana`. Repare que `caio.nome` é outro atributo, de outro objeto: mudar um não afeta o outro.

### Valores padrão

O objeto `caio` nunca recebeu uma idade, e mesmo assim o programa mostrou `0`. Diferente das variáveis locais, **atributos recebem um valor padrão** quando o objeto é criado:

| Tipo do atributo | Valor padrão |
|---|---|
| números (`int`, `double`...) | `0` (ou `0.0`) |
| `boolean` | `false` |
| `char` | o caractere nulo (`'\u0000'`) |
| objetos, como `String` | `null` |

> [!NOTE]
> Variáveis locais, declaradas dentro de métodos, continuam sem valor padrão: precisam receber um valor antes de serem lidas, como você viu no módulo Fundamentos.

### Várias classes no mesmo arquivo

O arquivo `Cadastro.java` tem duas classes. Isso é permitido, com duas regras:

- Só **uma** classe pode ser `public`, e ela precisa ter o mesmo nome do arquivo. As outras ficam sem modificador, como `class Pessoa`.
- Para executar com `java Cadastro.java`, a classe que tem o `main` precisa ser a **primeira** do arquivo. O Java 21 executa a primeira classe que encontra.

Nos exemplos desta e das próximas aulas, a classe com o `main` vem sempre primeiro. No fim desta aula, você verá como separar cada classe em seu próprio arquivo, que é o jeito usado em projetos reais.

## Métodos: as ações de um objeto

Até agora, `Pessoa` só guarda dados. Um **método** é um bloco de código com nome, que fica dentro da classe e descreve uma ação. Você já usou vários métodos prontos, como `println` e `length()`. Agora vai escrever os seus.

### Um método simples

```java
public class Apresentacao {
    public static void main(String[] args) {
        Pessoa ana = new Pessoa();
        ana.nome = "Ana";
        ana.idade = 30;
        ana.apresentar();

        Pessoa caio = new Pessoa();
        caio.nome = "Caio";
        caio.idade = 25;
        caio.apresentar();
    }
}

class Pessoa {
    String nome;
    int idade;

    void apresentar() {
        System.out.println("Oi, eu sou " + nome + " e tenho " + idade + " anos.");
    }
}
```

Saída esperada:

```text
Oi, eu sou Ana e tenho 30 anos.
Oi, eu sou Caio e tenho 25 anos.
```

A declaração `void apresentar() { ... }` tem três partes:

- `void` diz que o método **não devolve** nenhum resultado; ele só executa uma ação.
- `apresentar` é o nome. Por convenção, métodos usam camelCase e costumam ser verbos.
- Os parênteses `()` vazios dizem que o método não recebe nenhuma informação extra.

Para **chamar** o método, use o objeto, um ponto e o nome com parênteses: `ana.apresentar()`. Repare que, dentro do método, `nome` e `idade` aparecem sozinhos, sem `ana.` na frente. Um método enxerga os atributos **do objeto pelo qual foi chamado**. Em `ana.apresentar()`, `nome` é o nome da Ana; em `caio.apresentar()`, é o nome do Caio. O mesmo código produz resultados diferentes conforme o objeto.

### Métodos que recebem informações: parâmetros

Às vezes a ação precisa de uma informação de fora. Por exemplo, para cumprimentar alguém, o método precisa saber quem. Essa informação é declarada entre os parênteses como um **parâmetro**, com tipo e nome, como uma variável:

```java
void cumprimentar(String outraPessoa) {
    System.out.println(nome + " diz: olá, " + outraPessoa + "!");
}
```

Na chamada, você passa o valor entre os parênteses. Esse valor se chama **argumento**:

```java
ana.cumprimentar("Bia");      // Ana diz: olá, Bia!
```

O argumento `"Bia"` é copiado para o parâmetro `outraPessoa`, que pode ser usado dentro do método como uma variável comum. Um método pode receber vários parâmetros, separados por vírgula: `void mover(int x, int y)`. Na chamada, os argumentos seguem a mesma ordem: `mover(3, 5)`.

### Métodos que devolvem um resultado: `return`

Muitos métodos calculam algo e **devolvem** o resultado para quem chamou. Nesse caso, no lugar de `void`, você escreve o **tipo do resultado**, e o método usa `return` para devolver o valor:

```java
boolean ehMaiorDeIdade() {
    return idade >= 18;
}

int anosAte(int idadeAlvo) {
    return idadeAlvo - idade;
}
```

- `boolean ehMaiorDeIdade()` devolve um `boolean`: `true` ou `false`.
- `int anosAte(int idadeAlvo)` recebe um `int` e devolve outro `int`.
- `return` encerra o método na hora e entrega o valor. Nenhuma linha depois do `return` é executada.

Quem chama pode guardar o resultado numa variável, usá-lo numa conta, num `if` ou num `println`. Juntando tudo:

```java
public class Metodos {
    public static void main(String[] args) {
        Pessoa ana = new Pessoa();
        ana.nome = "Ana";
        ana.idade = 16;

        ana.cumprimentar("Bia");

        if (ana.ehMaiorDeIdade()) {
            System.out.println("Pode tirar carteira.");
        } else {
            int faltam = ana.anosAte(18);
            System.out.println("Faltam " + faltam + " anos para a carteira.");
        }

        ana.fazerAniversario();
        System.out.println("Nova idade: " + ana.idade);
    }
}

class Pessoa {
    String nome;
    int idade;

    void cumprimentar(String outraPessoa) {
        System.out.println(nome + " diz: olá, " + outraPessoa + "!");
    }

    boolean ehMaiorDeIdade() {
        return idade >= 18;
    }

    int anosAte(int idadeAlvo) {
        return idadeAlvo - idade;
    }

    void fazerAniversario() {
        idade++;
    }
}
```

Saída esperada:

```text
Ana diz: olá, Bia!
Faltam 2 anos para a carteira.
Nova idade: 17
```

O método `fazerAniversario()` mostra outra coisa importante: um método pode **alterar os atributos** do objeto. Depois da chamada, `ana.idade` passou de 16 para 17.

> [!WARNING]
> Um método que declara um tipo de resultado precisa **sempre** chegar a um `return`. Se algum caminho terminar sem `return`, como um `if` sem `else`, o compilador acusa `missing return statement` ("falta a instrução return").

### Anatomia de um método

```text
 tipo do resultado   nome         parâmetros
        │             │               │
       int         anosAte    (int idadeAlvo)  {
                                                   return idadeAlvo - idade;
                                               }
```

Comparando com o `main`: `public static void main(String[] args)` é um método que não devolve nada (`void`), se chama `main` e recebe um parâmetro chamado `args`. O `public` e o `static` serão explicados nas próximas aulas.

## Variáveis guardam referências

Uma variável cujo tipo é uma classe **não guarda o objeto em si**; guarda a referência, o "endereço" do objeto. Isso tem uma consequência importante: copiar a variável copia o endereço, não o objeto.

```java
public class Referencias {
    public static void main(String[] args) {
        Pessoa a = new Pessoa();
        a.nome = "Ana";

        Pessoa b = a;
        b.nome = "Bia";

        System.out.println(a.nome);
        System.out.println(a == b);

        Pessoa c = new Pessoa();
        c.nome = "Bia";
        System.out.println(b == c);
    }
}

class Pessoa {
    String nome;
}
```

Saída esperada:

```text
Bia
true
false
```

```text
a ──┐
    ├──►  [ Pessoa: nome = "Bia" ]
b ──┘

c ─────►  [ Pessoa: nome = "Bia" ]
```

- `Pessoa b = a;` não cria uma pessoa nova. `a` e `b` passam a apontar para o **mesmo** objeto. Por isso, mudar o nome por `b` muda o que se vê por `a`.
- `==` entre objetos compara **referências**: responde se as duas variáveis apontam para o mesmo objeto. `a == b` é `true`.
- `b` e `c` têm o mesmo nome, mas são objetos diferentes, criados com dois `new`. Por isso `b == c` é `false`.

Você viu esse mesmo comportamento com arrays, no módulo Fundamentos: arrays também são objetos.

## `null`: nenhuma referência

Uma variável de objeto pode valer `null`, que significa "não aponta para nenhum objeto". Tentar usar um atributo ou método por uma referência `null` compila, mas interrompe o programa:

```java
public class Nulo {
    public static void main(String[] args) {
        Pessoa p = null;
        p.apresentar();
    }
}

class Pessoa {
    void apresentar() {
        System.out.println("Oi!");
    }
}
```

```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "Pessoa.apresentar()" because "<local1>" is null
	at Nulo.main(Nulo.java:4)
```

A mensagem diz: "não é possível chamar `Pessoa.apresentar()` porque a variável é `null`". O `<local1>` é como o Java se refere à variável local número 1 do método quando o código foi compilado sem os nomes das variáveis (a número 0 é o parâmetro `args`); aqui, é a variável `p`. A linha `at Nulo.main(Nulo.java:4)` aponta onde o erro aconteceu.

> [!CAUTION]
> `NullPointerException` é um dos erros mais comuns em Java. Quando aparecer, procure, na linha indicada, qual variável está `null` e por que ela não recebeu um objeto.

## Imprimindo um objeto

Se você passar um objeto direto para o `println`, o Java chama um método chamado `toString()` desse objeto. Como `Pessoa` não define o seu, é usado um padrão que mostra o nome da classe, um `@` e um código, algo como `Pessoa@4b9e255`. Na aula de herança, você vai escrever o seu próprio `toString()` para mostrar algo útil.

## Cada classe no seu arquivo

Em projetos reais, cada classe fica no seu próprio arquivo, com o mesmo nome dela. Para experimentar, crie uma pasta nova com dois arquivos:

`Pessoa.java`:

```java
public class Pessoa {
    String nome;
}
```

`Principal.java`:

```java
public class Principal {
    public static void main(String[] args) {
        Pessoa p = new Pessoa();
        p.nome = "Ana";
        System.out.println(p.nome);
    }
}
```

Agora compile e execute pelo terminal, dentro dessa pasta:

```text
javac Principal.java
java Principal
```

Saída esperada:

```text
Ana
```

Ao compilar `Principal.java`, o `javac` percebe que o código usa a classe `Pessoa`, encontra `Pessoa.java` na mesma pasta e compila os dois arquivos. Rode `ls` e você verá `Pessoa.class` e `Principal.class`.

> [!IMPORTANT]
> No Java 21, o atalho `java Principal.java` só funciona com **um arquivo**. Se você tentá-lo antes de compilar, ele responde `error: cannot find symbol` para a classe que está no outro arquivo. Depois de um `javac`, ele pode dar outro erro, como `IllegalAccessError`. Com classes em vários arquivos, use sempre `javac` e depois `java Principal`, sem o `.java`.

## Pratique

**1.** Sem executar, diga o que este programa mostra:

```java
public class Teste {
    public static void main(String[] args) {
        Lampada sala = new Lampada();
        Lampada quarto = new Lampada();
        sala.ligar();
        System.out.println(sala.ligada + " " + quarto.ligada);
    }
}

class Lampada {
    boolean ligada;

    void ligar() {
        ligada = true;
    }
}
```

<details>
<summary>Ver resposta</summary>

```text
true false
```

`ligar()` foi chamado só para `sala`. O atributo `ligada` de `quarto` ficou com o valor padrão, `false`.

</details>

**2.** Neste trecho, quantos objetos `Lampada` existem?

```java
Lampada a = new Lampada();
Lampada b = a;
Lampada c = new Lampada();
```

<details>
<summary>Ver resposta</summary>

Dois. Cada `new` cria um objeto. `b = a` só copia a referência, então `a` e `b` apontam para o mesmo objeto.

</details>

**3.** Crie o programa `Retangulos.java` com uma classe `Retangulo` que tenha os atributos `double largura` e `double altura` e dois métodos: `area()`, que devolve largura × altura, e `perimetro()`, que devolve 2 × (largura + altura). No `main`, crie um retângulo de 3 por 4 e mostre:

```text
Área: 12.0
Perímetro: 14.0
```

<details>
<summary>Ver uma pista</summary>

Os dois métodos devolvem `double` e não recebem parâmetros, porque usam os atributos do próprio objeto: `double area() { return largura * altura; }`. Lembre de colocar a classe com o `main` primeiro.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Retangulos {
    public static void main(String[] args) {
        Retangulo r = new Retangulo();
        r.largura = 3;
        r.altura = 4;
        System.out.println("Área: " + r.area());
        System.out.println("Perímetro: " + r.perimetro());
    }
}

class Retangulo {
    double largura;
    double altura;

    double area() {
        return largura * altura;
    }

    double perimetro() {
        return 2 * (largura + altura);
    }
}
```

Saída esperada:

```text
Área: 12.0
Perímetro: 14.0
```

</details>

## Resumo

- **Classe** é o molde; **objeto** (ou instância) é uma coisa concreta criada com `new`.
- **Atributos** são os dados de cada objeto. Eles recebem valor padrão: `0`, `false`, `'\u0000'` ou `null`.
- **Métodos** são as ações. `void` indica que o método não devolve nada; um tipo, como `int`, indica o que ele devolve com `return`.
- **Parâmetros** são as informações que o método recebe; os valores passados na chamada são os **argumentos**.
- O ponto (`.`) acessa atributos e métodos de um objeto: `ana.nome`, `ana.apresentar()`.
- Variáveis de objeto guardam **referências**. `b = a` faz as duas apontarem para o mesmo objeto, e `==` compara referências.
- Usar uma referência `null` lança `NullPointerException`.
- Num arquivo, só uma classe pode ser `public`. Para `java Arquivo.java`, a classe com o `main` vem primeiro. Com vários arquivos, use `javac` e `java`.
