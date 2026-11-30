// verifica: aula excecoes-personalizadas, exemplo 4 do Markdown (04-excecoes-personalizadas.md)
// saida:
// Ana matriculada
// Erro: Caio tem menos de 16 anos
public class Matricula {
    public static void main(String[] args) {
        try {
            matricular("Ana", 17);
            matricular("Caio", 14);
        } catch (IdadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    static void matricular(String nome, int idade) throws IdadeInvalidaException {
        if (idade < 16) {
            throw new IdadeInvalidaException(nome + " tem menos de 16 anos");
        }
        System.out.println(nome + " matriculada");
    }
}

class IdadeInvalidaException extends Exception {
    IdadeInvalidaException(String mensagem) {
        super(mensagem);
    }
}
