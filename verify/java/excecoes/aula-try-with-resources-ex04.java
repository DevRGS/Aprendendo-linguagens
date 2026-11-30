// verifica: aula try-with-resources, exemplo 4 do Markdown (05-try-with-resources.md)
// saida:
// abrindo R
// usando
// fechando R
public class Java9 {
    public static void main(String[] args) {
        Recurso r = new Recurso("R");
        try (r) {
            System.out.println("usando");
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
