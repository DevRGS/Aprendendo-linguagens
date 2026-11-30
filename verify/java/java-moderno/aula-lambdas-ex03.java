// verifica: aula lambdas, exemplo 3 do Markdown (01-lambdas.md)
// saida:
// false
// 8
// Olá, Ana!
// sem nome
// 5
import java.util.function.*;

public class Funcionais {
    public static void main(String[] args) {
        Predicate<String> longo = s -> s.length() > 5;
        Function<Integer, Integer> dobro = x -> x * 2;
        Consumer<String> saudar = nome -> System.out.println("Olá, " + nome + "!");
        Supplier<String> padrao = () -> "sem nome";
        BiFunction<Integer, Integer, Integer> soma = (a, b) -> a + b;

        System.out.println(longo.test("Java"));
        System.out.println(dobro.apply(4));
        saudar.accept("Ana");
        System.out.println(padrao.get());
        System.out.println(soma.apply(2, 3));
    }
}
