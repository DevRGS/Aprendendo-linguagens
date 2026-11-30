// verifica: aula construtores, exemplo 2 do Markdown (02-construtores.md)
// saida:
// null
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
