// verifica: aula lambdas, exemplo 7 do Markdown (01-lambdas.md)
// saida:
// Soma: 11
// Subtração: 5
// Maior: 8
import java.util.function.BiFunction;

public class Calculadora {
    public static void main(String[] args) {
        System.out.println("Soma: " + calcular(8, 3, (a, b) -> a + b));
        System.out.println("Subtração: " + calcular(8, 3, (a, b) -> a - b));
        System.out.println("Maior: " + calcular(8, 3, Math::max));
    }

    static int calcular(int a, int b, BiFunction<Integer, Integer, Integer> operacao) {
        return operacao.apply(a, b);
    }
}
