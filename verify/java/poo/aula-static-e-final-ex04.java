// verifica: aula static-e-final, exemplo 4 do Markdown (06-static-e-final.md)
// saida:
// A-001 Caneta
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
