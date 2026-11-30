// verifica: aula classes-e-objetos, exemplo 2 do Markdown (01-classes-e-objetos.md)
// saida:
// Oi, eu sou Ana e tenho 30 anos.
// Oi, eu sou Caio e tenho 25 anos.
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
