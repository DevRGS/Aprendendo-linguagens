// verifica: aula lambdas, exemplo 6 do Markdown (01-lambdas.md)
// erro-contem: local variables referenced from a lambda expression must be final or effectively final
// espera: erro-de-compilacao
import java.util.*;

public class SomaErrada {
    public static void main(String[] args) {
        int total = 0;
        List.of(1, 2, 3).forEach(n -> total += n);
        System.out.println(total);
    }
}
