// verifica: aula classes-e-objetos, exemplo 1 do Markdown (01-classes-e-objetos.md)
// saida:
// Ana, 30
// Caio, 0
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
