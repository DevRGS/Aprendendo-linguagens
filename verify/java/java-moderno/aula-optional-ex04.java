// verifica: aula optional, exemplo 4 do Markdown (03-optional.md)
// saida:
// Erro: Cliente não encontrado
import java.util.Optional;

public class Obrigatorio {
    public static void main(String[] args) {
        try {
            String email = buscarEmail("Zé")
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));
            System.out.println(email);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    static Optional<String> buscarEmail(String nome) {
        if ("Ana".equals(nome)) {
            return Optional.of("ana@exemplo.com");
        }
        return Optional.empty();
    }
}
