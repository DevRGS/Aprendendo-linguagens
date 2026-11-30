// verifica: aula streams, exemplo 7 do Markdown (02-streams.md)
// espera: excecao IllegalStateException
import java.util.stream.Stream;

public class UsoUnico {
    public static void main(String[] args) {
        Stream<String> letras = Stream.of("a", "b");
        System.out.println(letras.count());
        System.out.println(letras.toList());
    }
}
