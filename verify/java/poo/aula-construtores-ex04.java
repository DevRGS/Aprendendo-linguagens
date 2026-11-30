// verifica: aula construtores, exemplo 4 do Markdown (02-construtores.md)
// saida:
// Preço inválido para Borracha. Usando 0.
// Caneta: 2.5
// Borracha: 0.0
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
