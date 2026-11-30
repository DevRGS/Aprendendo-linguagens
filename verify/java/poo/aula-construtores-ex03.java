// verifica: aula construtores, exemplo 3 do Markdown (02-construtores.md)
// erro-contem: constructor Pessoa in class Pessoa cannot be applied to given types;
// espera: erro-de-compilacao
public class SemPadrao {
    public static void main(String[] args) {
        Pessoa p = new Pessoa();
    }
}

class Pessoa {
    String nome;

    Pessoa(String nome) {
        this.nome = nome;
    }
}
