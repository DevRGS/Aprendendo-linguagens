# Checked, unchecked, throw e throws

Até agora, as exceções vinham da biblioteca do Java: `parseInt` lançava `NumberFormatException`, a divisão lançava `ArithmeticException`. Nesta aula você vai aprender a **lançar** exceções no seu próprio código, com `throw`, e a entender a diferença entre exceções **checked** e **unchecked**, que decide quando o compilador obriga você a tratar uma exceção.

## Lançando uma exceção com `throw`

Na aula de construtores, um preço negativo era trocado por zero, com um aviso. Mas isso esconde o problema: quem criou o produto com preço negativo provavelmente cometeu um erro e deveria ficar sabendo. A forma adequada de recusar um valor inválido é **lançar uma exceção**:

```java
public class Saque {
    public static void main(String[] args) {
        sacar(50);
        sacar(-10);
        System.out.println("Fim");
    }

    static void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque inválido: " + valor);
        }
        System.out.println("Sacando " + valor);
    }
}
```

```text
Sacando 50.0
Exception in thread "main" java.lang.IllegalArgumentException: Valor de saque inválido: -10.0
	at Saque.sacar(Saque.java:10)
	at Saque.main(Saque.java:4)
```

A linha `throw new IllegalArgumentException("...")` faz duas coisas:

1. `new IllegalArgumentException("...")` cria o objeto da exceção, com uma mensagem que explica o problema. É um objeto como outro qualquer, criado com `new`.
2. `throw` **lança** esse objeto. O método é interrompido na hora, como num `return`, mas sinalizando um erro. A exceção sobe pela pilha até ser tratada ou derrubar o programa.

`IllegalArgumentException` ("argumento ilegal") é a exceção padrão do Java para dizer "o valor recebido não é válido". Quem chama `sacar` pode tratá-la com `try`/`catch`:

```java
public class SaqueTratado {
    public static void main(String[] args) {
        try {
            sacar(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("Fim");
    }

    static void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque inválido: " + valor);
        }
        System.out.println("Sacando " + valor);
    }
}
```

Saída esperada:

```text
Erro: Valor de saque inválido: -10.0
Fim
```

Repare na divisão de responsabilidades: o método `sacar` **detecta** o problema e lança a exceção; o `main` **decide** o que fazer com ela.

## Checked e unchecked

O compilador trata as exceções de dois jeitos diferentes, conforme a posição delas na hierarquia:

| Tipo | Quais são | O compilador obriga a tratar? |
|---|---|---|
| **Unchecked** (não verificadas) | `RuntimeException` e suas subclasses, `Error` e suas subclasses | não |
| **Checked** (verificadas) | todas as outras, como `Exception` e `IOException` | **sim** |

Todas as exceções que você viu até agora são unchecked: `ArithmeticException`, `NullPointerException`, `NumberFormatException`, `IllegalArgumentException`. Por isso, você nunca foi obrigado a escrever `try`/`catch` para elas.

Já para uma exceção **checked**, o compilador exige que todo código que possa lançá-la faça uma de duas coisas:

1. **Tratar** a exceção com `try`/`catch`; ou
2. **Declarar** a exceção com `throws` na assinatura do método, passando a responsabilidade para quem chamar.

Se o código não fizer nenhuma das duas, ele não compila.

### Um exemplo com arquivos

Ler um arquivo é o caso clássico de exceção checked. O arquivo pode não existir, pode não ter permissão de leitura, o disco pode falhar. O método `Files.readString` (Java 11+), que lê um arquivo inteiro como texto, declara que pode lançar `IOException` ("exceção de entrada e saída"). Veja o que acontece se você ignorar isso:

```java
import java.nio.file.Files;
import java.nio.file.Path;

public class SemTratar {
    public static void main(String[] args) {
        String conteudo = Files.readString(Path.of("dados.txt"));
        System.out.println(conteudo);
    }
}
```

```text
SemTratar.java:6: error: unreported exception IOException; must be caught or declared to be thrown
        String conteudo = Files.readString(Path.of("dados.txt"));
                                          ^
1 error
```

A mensagem diz: "exceção `IOException` não informada; ela precisa ser capturada ou declarada como lançada". O compilador recusa o código **antes** de rodar, porque ler um arquivo pode falhar e o programa não diz o que fazer nesse caso.

Corrigindo com as duas formas, tratar e declarar:

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LerArquivo {
    public static void main(String[] args) {
        try {
            System.out.println(ler(Path.of("dados.txt")));
        } catch (IOException e) {
            System.out.println("Não consegui ler: " + e.getMessage());
        }
    }

    static String ler(Path caminho) throws IOException {
        return Files.readString(caminho);
    }
}
```

Se não houver um arquivo `dados.txt` na pasta, a saída esperada é:

```text
Não consegui ler: dados.txt
```

- O método `ler` **declara** a exceção com `throws IOException`. Ele não sabe o que fazer se o arquivo não existir, então avisa quem o chamar: "posso lançar `IOException`".
- O `main` chama `ler` e **trata** a exceção com `try`/`catch`. Sem esse `try`, o `main` também teria de declarar `throws IOException`.
- `Path.of("dados.txt")` representa o caminho de um arquivo, e `e.getMessage()` devolve o nome do arquivo que não foi encontrado.

Crie um arquivo `dados.txt` com algum texto na mesma pasta e execute de novo: agora o conteúdo do arquivo aparece.

> [!NOTE]
> A exceção lançada quando o arquivo não existe é uma `NoSuchFileException`, uma subclasse de `IOException`. Por isso, o `catch (IOException e)` a captura. Lembre: o `catch` pega o tipo indicado e todas as subclasses dele.

### Por que existem os dois tipos

A ideia por trás da divisão é:

- **Checked** serve para problemas que **não dependem de você** e que quem chama consegue prever e contornar: um arquivo que não existe, uma rede fora do ar. O compilador força você a pensar nesses casos.
- **Unchecked** serve para **erros de programação**: um argumento inválido, um `null` onde não devia, um índice errado. A solução é corrigir o código, e não envolver tudo em `try`/`catch`. Seria impraticável tratar toda possível `NullPointerException` do programa.

> [!TIP]
> Se você está escrevendo um método e quer recusar um argumento inválido, lance uma exceção unchecked, como `IllegalArgumentException`. Assim, quem chama não é obrigado a escrever `try`/`catch` em cada chamada correta.

## `throw` e `throws` não são a mesma coisa

Os nomes são quase iguais, mas os papéis são diferentes:

| | `throw` | `throws` |
|---|---|---|
| O que faz | **lança** uma exceção agora | **avisa** que o método pode lançar uma exceção |
| Onde aparece | dentro do corpo do método | na assinatura do método, depois dos parênteses |
| Seguido de | um objeto: `throw new IllegalArgumentException("...")` | um ou mais tipos: `throws IOException` |

Um método pode declarar vários tipos, separados por vírgula: `void processar() throws IOException, InterruptedException`. Declarar exceções unchecked com `throws` é permitido, mas opcional; para as checked, é obrigatório, a menos que o método as trate.

## Pratique

**1.** Classifique cada exceção como checked ou unchecked: `IOException`, `NullPointerException`, `IllegalArgumentException`, `NumberFormatException`.

<details>
<summary>Ver resposta</summary>

Só `IOException` é checked. As outras três descendem de `RuntimeException`, então são unchecked.

</details>

**2.** Este método compila? Por quê?

```java
static void validarIdade(int idade) {
    if (idade < 0) {
        throw new IllegalArgumentException("Idade negativa");
    }
}
```

<details>
<summary>Ver resposta</summary>

Compila. `IllegalArgumentException` é unchecked, então o método não precisa declarar `throws` e quem chama não é obrigado a tratar.

</details>

**3.** Crie o programa `Notas.java` com um método `static double media(double[] notas)` que lance `IllegalArgumentException` com a mensagem `"Nenhuma nota informada"` quando o array estiver vazio. No `main`, chame o método com `{8.0, 6.0}` e depois com um array vazio (`new double[0]`), tratando a exceção:

```text
Média: 7.0
Erro: Nenhuma nota informada
```

<details>
<summary>Ver uma pista</summary>

No início do método, teste `if (notas.length == 0)` e lance a exceção. No `main`, coloque as duas chamadas dentro de um `try`, cada uma num `println`.

</details>

<details>
<summary>Ver solução</summary>

```java
public class Notas {
    public static void main(String[] args) {
        try {
            System.out.println("Média: " + media(new double[] {8.0, 6.0}));
            System.out.println("Média: " + media(new double[0]));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    static double media(double[] notas) {
        if (notas.length == 0) {
            throw new IllegalArgumentException("Nenhuma nota informada");
        }
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }
}
```

Saída esperada:

```text
Média: 7.0
Erro: Nenhuma nota informada
```

`new double[] {8.0, 6.0}` cria um array já preenchido no meio de uma expressão, como argumento.

</details>

## Resumo

- `throw new TipoDeExcecao("mensagem")` **lança** uma exceção e interrompe o método.
- `IllegalArgumentException` é a exceção padrão para recusar um argumento inválido.
- **Unchecked**: `RuntimeException`, `Error` e suas subclasses. O compilador não obriga a tratar.
- **Checked**: as demais, como `IOException`. O compilador exige tratar com `try`/`catch` **ou** declarar com `throws`; senão, acusa `unreported exception`.
- Checked: problemas externos que dá para prever e contornar. Unchecked: erros de programação.
- `throw` lança agora, dentro do método; `throws` declara, na assinatura, o que o método pode lançar.
