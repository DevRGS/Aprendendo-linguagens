// verifica: aula construtores, exemplo 1 do Markdown (02-construtores.md)
// saida:
// Ana, 30
// Caio, 25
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
