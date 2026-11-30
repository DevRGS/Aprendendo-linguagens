# Construtores

Na aula anterior, você criava um objeto vazio e depois preenchia atributo por atributo:

```java
Pessoa ana = new Pessoa();
ana.nome = "Ana";
ana.idade = 30;
```

Isso tem dois problemas. É repetitivo, e nada obriga quem cria o objeto a preencher tudo: é fácil esquecer uma linha e acabar com uma pessoa sem nome (`null`). Um **construtor** resolve os dois: ele recebe os dados já no momento da criação e garante que todo objeto nasça completo.

## O que é um construtor

Um construtor é um bloco parecido com um método, que roda **automaticamente** a cada `new`. Ele tem duas características que o diferenciam de um método comum:

- Tem **o mesmo nome da classe**, inclusive nas maiúsculas.
- **Não tem tipo de retorno**, nem mesmo `void`.

```java
public class Construtor {
    public static void main(String[] args) {
        Pessoa ana = new Pessoa("Ana", 30);
        Pessoa caio = new Pessoa("Caio", 25);
        System.out.println(ana.nome + ", " + ana.idade);
        System.out.println(caio.nome + ", " + caio.idade);
    }
}

class Pessoa {
    String nome;
    int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
}
```

Saída esperada:

```text
Ana, 30
Caio, 25
```

O que acontece em `new Pessoa("Ana", 30)`:

1. O `new` cria um objeto `Pessoa` na memória, com os atributos nos valores padrão (`null` e `0`).
2. O construtor é executado, recebendo `"Ana"` no parâmetro `nome` e `30` no parâmetro `idade`.
3. Dentro do construtor, os valores dos parâmetros são copiados para os atributos.
4. O `new` devolve a referência para o objeto, agora preenchido, e ela é guardada em `ana`.

## `this`: o próprio objeto

Dentro de uma classe, a palavra `this` é uma referência ao **objeto que está sendo usado** naquele momento. No construtor, é o objeto que está sendo criado.

O `this` é necessário no exemplo porque os parâmetros têm o **mesmo nome** dos atributos. Dentro do construtor, o nome `nome` sozinho se refere ao **parâmetro**, que é a variável mais próxima. Para chegar ao **atributo**, escreva `this.nome`:

```text
this.nome  =  nome;
    │          │
 atributo   parâmetro
(do objeto) (recebido no new)
```

> [!WARNING]
> Sem o `this`, a linha `nome = nome;` copia o parâmetro para ele mesmo, e o atributo continua `null`. O código compila sem erro, mas não faz o que você queria.

Veja o problema acontecendo:

```java
public class SemThis {
    public static void main(String[] args) {
        Pessoa p = new Pessoa("Ana");
        System.out.println(p.nome);
    }
}

class Pessoa {
    String nome;

    Pessoa(String nome) {
        nome = nome;
    }
}
```

Saída esperada:

```text
null
```

Uma alternativa seria dar nomes diferentes aos parâmetros, como `Pessoa(String n)` e `nome = n;`. Funciona, mas usar o mesmo nome com `this` é a convenção em Java, porque deixa claro qual parâmetro vai para qual atributo.

## O construtor padrão

Na aula anterior, as classes não tinham construtor, e mesmo assim `new Pessoa()` funcionava. Isso acontece porque, quando uma classe **não declara nenhum** construtor, o compilador cria um automaticamente: sem parâmetros e sem nenhuma instrução. Ele se chama **construtor padrão**.

> [!IMPORTANT]
> Assim que você declara **qualquer** construtor, o compilador deixa de criar o padrão. Na classe `Pessoa` com o construtor `Pessoa(String nome, int idade)`, a linha `new Pessoa()` não compila mais.

```java
public class SemPadrao {
    public static void main(String[] args) {
        Pessoa p = new Pessoa();
    }
}

class Pessoa {
    String nome;

    Pessoa(String nome) {
        this.nome = nome;
    }
}
```

```text
SemPadrao.java:3: error: constructor Pessoa in class Pessoa cannot be applied to given types;
        Pessoa p = new Pessoa();
                   ^
  required: String
  found:    no arguments
  reason: actual and formal argument lists differ in length
1 error
```

A mensagem diz: "o construtor `Pessoa` não pode ser aplicado aos tipos informados". As linhas seguintes explicam: era necessário (`required`) um `String`, e não foi encontrado nenhum argumento (`found: no arguments`). Isso é exatamente o que se quer: agora é impossível criar uma pessoa sem nome.

## Validando os dados na criação

Como o construtor é o caminho obrigatório para criar o objeto, ele é um bom lugar para conferir se os dados fazem sentido:

```java
public class Validacao {
    public static void main(String[] args) {
        Produto caneta = new Produto("Caneta", 2.5);
        Produto erro = new Produto("Borracha", -1);
        System.out.println(caneta.nome + ": " + caneta.preco);
        System.out.println(erro.nome + ": " + erro.preco);
    }
}

class Produto {
    String nome;
    double preco;

    Produto(String nome, double preco) {
        this.nome = nome;
        if (preco < 0) {
            System.out.println("Preço inválido para " + nome + ". Usando 0.");
            this.preco = 0;
        } else {
            this.preco = preco;
        }
    }
}
```

Saída esperada:

```text
Preço inválido para Borracha. Usando 0.
Caneta: 2.5
Borracha: 0.0
```

Aqui o construtor troca um preço negativo por zero e avisa. No módulo Exceções, você vai aprender a recusar dados inválidos de um jeito mais adequado: interrompendo a criação do objeto.

## Vários construtores (sobrecarga)

Uma classe pode ter **mais de um** construtor, desde que cada um tenha uma lista de parâmetros diferente (em quantidade, tipo ou ordem). Isso se chama **sobrecarga**. O Java escolhe qual construtor executar comparando os argumentos do `new` com os parâmetros de cada um.

Para não repetir código, um construtor pode chamar outro da mesma classe com `this(...)`:

```java
public class Sobrecarga {
    public static void main(String[] args) {
        Pessoa ana = new Pessoa("Ana", 30);
        Pessoa bia = new Pessoa("Bia");
        System.out.println(ana.nome + ", " + ana.idade);
        System.out.println(bia.nome + ", " + bia.idade);
    }
}

class Pessoa {
    String nome;
    int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    Pessoa(String nome) {
        this(nome, 0);
    }
}
```

Saída esperada:

```text
Ana, 30
Bia, 0
```

- `new Pessoa("Ana", 30)` tem dois argumentos, então usa o primeiro construtor.
- `new Pessoa("Bia")` tem um argumento, então usa o segundo, que repassa o trabalho ao primeiro com `this(nome, 0)`.

Repare na diferença entre os dois usos de `this`: `this.nome` (com ponto) acessa um atributo; `this(...)` (com parênteses) chama outro construtor.

> [!NOTE]
> No Java 21, `this(...)` precisa ser a **primeira instrução** do construtor. Se vier depois de outra linha, o `javac` acusa `call to this must be first statement in constructor` ("a chamada a this precisa ser a primeira instrução do construtor"). Versões mais novas do Java passaram a permitir algumas instruções antes dessa chamada, mas esta trilha segue o Java 21.

## Pratique

**1.** Sem executar, diga o que este programa mostra:

```java
public class Teste {
    public static void main(String[] args) {
        Carro c = new Carro("Fusca");
        System.out.println(c.modelo + " " + c.ano);
    }
}

class Carro {
    String modelo;
    int ano;

    Carro(String modelo) {
        this.modelo = modelo;
        ano = 2024;
    }
}
```

<details>
<summary>Ver resposta</summary>

```text
Fusca 2024
```

`ano = 2024;` funciona sem `this`, porque não há parâmetro chamado `ano` que esconda o atributo. O `this` só é obrigatório quando um parâmetro tem o mesmo nome do atributo.

</details>

**2.** A classe abaixo compila? Se não, por quê?

```java
class Livro {
    String titulo;

    Livro(String titulo) {
        this.titulo = titulo;
    }
}

// no main:
Livro l = new Livro();
```

<details>
<summary>Ver resposta</summary>

Não compila. Como a classe declara o construtor `Livro(String titulo)`, o compilador não cria o construtor padrão, e `new Livro()` não tem um construtor correspondente. Use `new Livro("Algum título")` ou declare também um construtor sem parâmetros.

</details>

**3.** Crie o programa `Contas.java` com uma classe `ContaBancaria` que tenha os atributos `String titular` e `double saldo` e dois construtores: um que recebe titular e saldo inicial, e outro que recebe só o titular e começa com saldo 0, chamando o primeiro com `this(...)`. No `main`, crie uma conta para "Ana" com 100 e outra para "Caio" sem saldo, e mostre:

```text
Ana: 100.0
Caio: 0.0
```

<details>
<summary>Ver uma pista</summary>

O segundo construtor fica assim: `ContaBancaria(String titular) { this(titular, 0); }`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Contas {
    public static void main(String[] args) {
        ContaBancaria a = new ContaBancaria("Ana", 100);
        ContaBancaria c = new ContaBancaria("Caio");
        System.out.println(a.titular + ": " + a.saldo);
        System.out.println(c.titular + ": " + c.saldo);
    }
}

class ContaBancaria {
    String titular;
    double saldo;

    ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    ContaBancaria(String titular) {
        this(titular, 0);
    }
}
```

Saída esperada:

```text
Ana: 100.0
Caio: 0.0
```

</details>

## Resumo

- O **construtor** roda automaticamente a cada `new`. Ele tem o mesmo nome da classe e **nenhum** tipo de retorno.
- `this` é a referência ao próprio objeto. `this.nome = nome` copia o parâmetro para o atributo de mesmo nome. Sem o `this`, o atributo não muda.
- Se a classe não declara nenhum construtor, o compilador cria o **construtor padrão**, sem parâmetros. Ao declarar qualquer construtor, o padrão deixa de existir.
- O construtor é um bom lugar para validar os dados do objeto.
- Uma classe pode ter vários construtores com parâmetros diferentes (**sobrecarga**). `this(...)` chama outro construtor e, no Java 21, precisa ser a primeira instrução.
