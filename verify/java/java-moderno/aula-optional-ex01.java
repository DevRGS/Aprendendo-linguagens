// verifica: aula optional, exemplo 1 do Markdown (03-optional.md)
// saida:
// Optional[ana@exemplo.com]
// Optional.empty
import java.util.Optional;

public class Busca {
    public static void main(String[] args) {
        Optional<String> email = buscarEmail("Ana");
        Optional<String> nada = buscarEmail("Zé");

        System.out.println(email);
        System.out.println(nada);
    }

    static Optional<String> buscarEmail(String nome) {
        if ("Ana".equals(nome)) {
            return Optional.of("ana@exemplo.com");
        }
        return Optional.empty();
    }
}
