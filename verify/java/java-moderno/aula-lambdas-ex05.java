// verifica: aula lambdas, exemplo 5 do Markdown (01-lambdas.md)
// saida:
// true
// false
import java.util.function.*;

public class Captura {
    public static void main(String[] args) {
        int limite = 3;
        Predicate<String> curto = s -> s.length() <= limite;
        System.out.println(curto.test("Ana"));
        System.out.println(curto.test("Carolina"));
    }
}
