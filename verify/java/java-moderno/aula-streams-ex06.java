// verifica: aula streams, exemplo 6 do Markdown (02-streams.md)
// saida:
// | sem operação terminal
// abc[a, c]
import java.util.stream.Stream;

public class Preguica {
    public static void main(String[] args) {
        Stream.of("a", "b", "c")
            .peek(s -> System.out.print(s))
            .filter(s -> !s.equals("b"));
        System.out.println("| sem operação terminal");

        System.out.println(Stream.of("a", "b", "c")
            .peek(s -> System.out.print(s))
            .filter(s -> !s.equals("b"))
            .toList());
    }
}
