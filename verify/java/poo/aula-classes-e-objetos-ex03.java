// verifica: aula classes-e-objetos, exemplo 3 do Markdown (01-classes-e-objetos.md)
// saida:
// Ana diz: olá, Bia!
// Faltam 2 anos para a carteira.
// Nova idade: 17
public class Metodos {
    public static void main(String[] args) {
        Pessoa ana = new Pessoa();
        ana.nome = "Ana";
        ana.idade = 16;

        ana.cumprimentar("Bia");

        if (ana.ehMaiorDeIdade()) {
            System.out.println("Pode tirar carteira.");
        } else {
            int faltam = ana.anosAte(18);
            System.out.println("Faltam " + faltam + " anos para a carteira.");
        }

        ana.fazerAniversario();
        System.out.println("Nova idade: " + ana.idade);
    }
}

class Pessoa {
    String nome;
    int idade;

    void cumprimentar(String outraPessoa) {
        System.out.println(nome + " diz: olá, " + outraPessoa + "!");
    }

    boolean ehMaiorDeIdade() {
        return idade >= 18;
    }

    int anosAte(int idadeAlvo) {
        return idadeAlvo - idade;
    }

    void fazerAniversario() {
        idade++;
    }
}
