// verifica: aula encapsulamento, exemplo 5 do Markdown (03-encapsulamento.md)
// saida:
// Estoque insuficiente
// Caderno: 6
public class Estoque {
    public static void main(String[] args) {
        Produto p = new Produto("Caderno");
        p.adicionar(10);
        p.retirar(15);
        p.retirar(4);
        System.out.println(p.getNome() + ": " + p.getQuantidade());
    }
}

class Produto {
    private String nome;
    private int quantidade;

    public Produto(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void adicionar(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida");
            return;
        }
        quantidade += qtd;
    }

    public void retirar(int qtd) {
        if (qtd > quantidade) {
            System.out.println("Estoque insuficiente");
            return;
        }
        quantidade -= qtd;
    }
}
