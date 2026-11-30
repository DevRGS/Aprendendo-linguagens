// verifica: aula optional, exemplo 3 do Markdown (03-optional.md)
// saida:
// true
// true
// ana@exemplo.com
// sem e-mail
// ANA@EXEMPLO.COM
// ?
// Enviando para ana@exemplo.com
import java.util.Optional;

public class Usando {
    public static void main(String[] args) {
        Optional<String> email = buscarEmail("Ana");
        Optional<String> nada = buscarEmail("Zé");

        System.out.println(email.isPresent());
        System.out.println(nada.isEmpty());

        System.out.println(email.orElse("sem e-mail"));
        System.out.println(nada.orElse("sem e-mail"));

        System.out.println(email.map(String::toUpperCase).orElse("?"));
        System.out.println(nada.map(String::toUpperCase).orElse("?"));

        email.ifPresent(e -> System.out.println("Enviando para " + e));
        nada.ifPresent(e -> System.out.println("Enviando para " + e));
    }

    static Optional<String> buscarEmail(String nome) {
        if ("Ana".equals(nome)) {
            return Optional.of("ana@exemplo.com");
        }
        return Optional.empty();
    }
}
