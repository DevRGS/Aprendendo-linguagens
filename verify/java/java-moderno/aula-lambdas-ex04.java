// verifica: aula lambdas, exemplo 4 do Markdown (01-lambdas.md)
// saida:
// JAVA
// 43
// Ana
// Bia
// Caio
import java.util.*;
import java.util.function.*;

public class Referencias {
    public static void main(String[] args) {
        Function<String, String> maiusculas = String::toUpperCase;
        Function<String, Integer> converter = Integer::parseInt;
        Consumer<String> mostrar = System.out::println;

        mostrar.accept(maiusculas.apply("java"));
        System.out.println(converter.apply("42") + 1);

        List<String> nomes = List.of("Ana", "Bia", "Caio");
        nomes.forEach(System.out::println);
    }
}
