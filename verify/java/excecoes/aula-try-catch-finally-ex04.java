// verifica: aula try-catch-finally, exemplo 4 do Markdown (02-try-catch-finally.md)
// saida:
// Entrada inválida: / by zero
public class MultiCatch {
    public static void main(String[] args) {
        String texto = "12";
        int divisor = 0;
        try {
            System.out.println(Integer.parseInt(texto) / divisor);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Entrada inválida: " + e.getMessage());
        }
    }
}
