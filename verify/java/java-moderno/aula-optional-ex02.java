// verifica: aula optional, exemplo 2 do Markdown (03-optional.md)
// saida:
// Optional[Aninha]
// Optional.empty
import java.util.*;

public class Embrulhar {
    public static void main(String[] args) {
        Map<String, String> apelidos = Map.of("Ana", "Aninha");

        Optional<String> a = Optional.ofNullable(apelidos.get("Ana"));
        Optional<String> b = Optional.ofNullable(apelidos.get("Caio"));

        System.out.println(a);
        System.out.println(b);
    }
}
