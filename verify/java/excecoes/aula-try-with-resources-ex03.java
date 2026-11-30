// verifica: aula try-with-resources, exemplo 3 do Markdown (05-try-with-resources.md)
// saida:
// abrindo R
// usando
// fechando R
// tratando: falhou
// finally
public class ComExcecao {
    public static void main(String[] args) {
        try (Recurso r = new Recurso("R")) {
            System.out.println("usando");
            throw new IllegalStateException("falhou");
        } catch (IllegalStateException e) {
            System.out.println("tratando: " + e.getMessage());
        } finally {
            System.out.println("finally");
        }
    }
}

class Recurso implements AutoCloseable {
    private final String nome;

    Recurso(String nome) {
        this.nome = nome;
        System.out.println("abrindo " + nome);
    }

    @Override
    public void close() {
        System.out.println("fechando " + nome);
    }
}
