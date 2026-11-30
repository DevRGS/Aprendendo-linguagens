// verifica: aula try-with-resources, exemplo 5 do Markdown (05-try-with-resources.md)
// saida:
// conectado a api
// enviando: olá
// desconectado de api
public class Conexoes {
    public static void main(String[] args) {
        try (Conexao c = new Conexao("api")) {
            c.enviar("olá");
        }
    }
}

class Conexao implements AutoCloseable {
    private final String servidor;

    Conexao(String servidor) {
        this.servidor = servidor;
        System.out.println("conectado a " + servidor);
    }

    void enviar(String msg) {
        System.out.println("enviando: " + msg);
    }

    @Override
    public void close() {
        System.out.println("desconectado de " + servidor);
    }
}
