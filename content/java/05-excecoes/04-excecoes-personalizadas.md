# Exceções personalizadas

As exceções da biblioteca padrão descrevem problemas genéricos: um argumento inválido, um arquivo que não existe, uma divisão por zero. Mas o seu programa tem problemas próprios, que fazem sentido no assunto dele: saldo insuficiente num banco, produto fora de estoque numa loja, matrícula duplicada numa escola.

Nesta aula você vai criar **suas próprias classes de exceção**. Com elas, o tipo da exceção já diz o que aconteceu, e quem a trata pode reagir de forma específica a cada problema.

## Criando uma exceção

Como exceções são objetos de classes que descendem de `Throwable`, criar uma exceção é criar uma classe que **estende** uma classe de exceção existente:

```java
class SaldoInsuficienteException extends Exception {
    SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
```

São poucas linhas, mas cada uma importa:

- **O nome termina em `Exception`.** É uma convenção que todo programador Java reconhece.
- **`extends Exception`** faz da classe uma exceção. Como `Exception` não é uma `RuntimeException`, esta exceção é **checked**.
- **`super(mensagem)`** repassa a mensagem para o construtor de `Exception`, que a guarda. Depois, `getMessage()` a devolve. Se o construtor não chamasse `super(mensagem)`, `getMessage()` devolveria `null`.

## Usando a exceção

Agora, a classe `Conta` pode lançar essa exceção quando um saque não for possível:

```java
public class Banco {
    public static void main(String[] args) {
        Conta conta = new Conta(100);
        try {
            conta.sacar(30);
            System.out.println("Saque de 30 feito. Saldo: " + conta.getSaldo());
            conta.sacar(150);
            System.out.println("Esta linha não roda");
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}

class SaldoInsuficienteException extends Exception {
    SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}

class Conta {
    private double saldo;

    Conta(double saldo) {
        this.saldo = saldo;
    }

    double getSaldo() {
        return saldo;
    }

    void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente: faltam " + (valor - saldo));
        }
        saldo -= valor;
    }
}
```

Saída esperada:

```text
Saque de 30 feito. Saldo: 70.0
Saldo insuficiente: faltam 80.0
```

Acompanhe:

1. O primeiro saque (30) é possível: o saldo passa a 70.
2. O segundo saque (150) é maior que o saldo. O método `sacar` lança a exceção, e o saldo **não é alterado**, porque o `throw` interrompe o método antes da linha `saldo -= valor`.
3. A exceção sobe para o `main`, que a captura e mostra a mensagem.

Como a exceção é **checked**, o método `sacar` precisa declará-la com `throws SaldoInsuficienteException`, e quem chama `sacar` precisa tratá-la ou declará-la também. O compilador garante que nenhum código esqueça que um saque pode falhar.

## Checked ou unchecked?

A superclasse escolhida define o tipo da sua exceção:

| A classe estende | A exceção é | Consequência |
|---|---|---|
| `Exception` | checked | quem chama **precisa** tratar ou declarar |
| `RuntimeException` | unchecked | tratar é **opcional** |

Use a mesma regra da aula anterior:

- **Checked** (`extends Exception`) para situações esperadas, que fazem parte do funcionamento normal do sistema e que quem chama deve tratar. Saldo insuficiente é um exemplo: acontece o tempo todo num banco, e o programa precisa reagir.
- **Unchecked** (`extends RuntimeException`) para erros de programação ou de configuração, que indicam que algo no código ou nos dados está errado.

> [!IMPORTANT]
> Só objetos de classes que estendem `Throwable`, direta ou indiretamente, podem ser lançados. Uma linha como `throw "erro";` não compila: `incompatible types: String cannot be converted to Throwable` ("tipos incompatíveis: `String` não pode ser convertido em `Throwable`").

## Exceções com informações extras

Como uma exceção é uma classe, ela pode ter atributos e métodos próprios. Isso permite que quem a trata tenha acesso a dados do problema, sem precisar extraí-los da mensagem:

```java
public class Loja {
    public static void main(String[] args) {
        try {
            vender("caneta", 15, 10);
        } catch (EstoqueInsuficienteException e) {
            System.out.println(e.getMessage());
            System.out.println("Disponível: " + e.getDisponivel());
        }
    }

    static void vender(String produto, int pedido, int estoque) throws EstoqueInsuficienteException {
        if (pedido > estoque) {
            throw new EstoqueInsuficienteException(produto, estoque);
        }
        System.out.println("Vendido: " + pedido + " " + produto);
    }
}

class EstoqueInsuficienteException extends Exception {
    private final int disponivel;

    EstoqueInsuficienteException(String produto, int disponivel) {
        super("Estoque insuficiente de " + produto);
        this.disponivel = disponivel;
    }

    int getDisponivel() {
        return disponivel;
    }
}
```

Saída esperada:

```text
Estoque insuficiente de caneta
Disponível: 10
```

O construtor monta a mensagem e guarda a quantidade disponível num atributo. Quem captura a exceção pode, por exemplo, oferecer ao cliente a quantidade que existe em estoque.

## Guardando a causa

Às vezes, você captura uma exceção de baixo nível e quer lançar outra, que faça mais sentido para quem chama. Por exemplo, um texto de configuração inválido gera uma `NumberFormatException`, mas, para o resto do programa, o problema real é "a configuração está inválida".

Nesses casos, passe a exceção original como **causa** da nova, para não perder a informação de onde o problema começou. As classes de exceção do Java têm um construtor que recebe a mensagem e a causa:

```java
public class Configuracao {
    public static void main(String[] args) {
        lerPorta("abc");
    }

    static int lerPorta(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new ConfigInvalidaException("Porta inválida na configuração", e);
        }
    }
}

class ConfigInvalidaException extends RuntimeException {
    ConfigInvalidaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
```

```text
Exception in thread "main" ConfigInvalidaException: Porta inválida na configuração
	at Configuracao.lerPorta(Configuracao.java:10)
	at Configuracao.main(Configuracao.java:3)
Caused by: java.lang.NumberFormatException: For input string: "abc"
	at java.base/java.lang.NumberFormatException.forInputString(NumberFormatException.java:67)
	at java.base/java.lang.Integer.parseInt(Integer.java:662)
	at java.base/java.lang.Integer.parseInt(Integer.java:778)
	at Configuracao.lerPorta(Configuracao.java:8)
	... 1 more
```

O stack trace mostra as duas exceções: primeiro a nova, `ConfigInvalidaException`, e, a partir de `Caused by:` ("causada por"), a original, `NumberFormatException`, com o texto exato que causou o problema. Quem for investigar o erro tem a explicação de alto nível e o detalhe técnico. A linha `... 1 more` ("mais 1") resume as linhas repetidas, que já apareceram na exceção de cima.

Essa é a saída ao compilar com `javac Configuracao.java` e executar com `java Configuracao`. Se você usar o atalho `java Configuracao.java`, a parte do `Caused by:` mostra algumas linhas a mais, de classes internas do Java que compilam e executam o arquivo. As linhas que apontam para o seu código são as mesmas.

Repare que o nome da sua exceção aparece sem pacote (`ConfigInvalidaException`), enquanto as da biblioteca aparecem com o nome completo (`java.lang.NumberFormatException`). Isso acontece porque a sua classe está no pacote sem nome.

> [!TIP]
> Ao trocar uma exceção por outra, sempre passe a original como causa. Lançar só `new ConfigInvalidaException("Porta inválida")`, sem a causa, apagaria o rastro do problema original.

## Pratique

**1.** Uma exceção personalizada `class ProdutoNaoEncontradoException extends RuntimeException`. Um método que a lança precisa declarar `throws`? E quem chama precisa de `try`/`catch`?

<details>
<summary>Ver resposta</summary>

Não precisa em nenhum dos dois casos. Como ela estende `RuntimeException`, é unchecked: declarar e tratar são opcionais.

</details>

**2.** O que `e.getMessage()` devolve se a classe de exceção for escrita assim?

```java
class MinhaException extends Exception {
    MinhaException(String mensagem) {
    }
}
```

<details>
<summary>Ver resposta</summary>

Devolve `null`. O construtor recebe a mensagem, mas não a repassa com `super(mensagem)`, então `Exception` nunca fica sabendo dela.

</details>

**3.** Crie o programa `Matricula.java` com uma exceção checked `IdadeInvalidaException` (com construtor que recebe a mensagem) e um método `static void matricular(String nome, int idade)` que a lança quando a idade for menor que 16, com a mensagem `nome + " tem menos de 16 anos"`. No `main`, matricule "Ana" (17) e "Caio" (14), tratando a exceção:

```text
Ana matriculada
Erro: Caio tem menos de 16 anos
```

<details>
<summary>Ver uma pista</summary>

A exceção estende `Exception`. Como ela é checked, o método `matricular` precisa de `throws IdadeInvalidaException` na assinatura.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Matricula {
    public static void main(String[] args) {
        try {
            matricular("Ana", 17);
            matricular("Caio", 14);
        } catch (IdadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    static void matricular(String nome, int idade) throws IdadeInvalidaException {
        if (idade < 16) {
            throw new IdadeInvalidaException(nome + " tem menos de 16 anos");
        }
        System.out.println(nome + " matriculada");
    }
}

class IdadeInvalidaException extends Exception {
    IdadeInvalidaException(String mensagem) {
        super(mensagem);
    }
}
```

Saída esperada:

```text
Ana matriculada
Erro: Caio tem menos de 16 anos
```

</details>

## Resumo

- Para criar uma exceção, estenda uma classe de exceção. Por convenção, o nome termina em `Exception`.
- Repasse a mensagem com `super(mensagem)`; depois, `getMessage()` a devolve.
- Estender `Exception` cria uma exceção **checked**; estender `RuntimeException` cria uma **unchecked**.
- Só é possível lançar objetos de classes que descendem de `Throwable`. `throw "erro";` não compila.
- Exceções podem ter atributos e métodos com informações extras sobre o problema.
- Ao trocar uma exceção por outra, passe a original como **causa** (`super(mensagem, causa)`). O stack trace mostra as duas, com `Caused by:`.
