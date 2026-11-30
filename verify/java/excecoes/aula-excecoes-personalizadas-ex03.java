// verifica: aula excecoes-personalizadas, exemplo 3 do Markdown (04-excecoes-personalizadas.md)
// espera: excecao ConfigInvalidaException
public class Configuracao {
    public static void main(String[] args) {
        lerPorta("abc");
    }

    static int lerPorta(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new ConfigInvalidaException("Porta inválida na configuração", e);
        }
    }
}

class ConfigInvalidaException extends RuntimeException {
    ConfigInvalidaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
