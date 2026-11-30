// verifica: aula try-catch-finally, exemplo 2 do Markdown (02-try-catch-finally.md)
// saida:
// Texto inválido
// Conta impossível
// 3
public class VariosCatch {
    public static void main(String[] args) {
        processar("12a", 1);
        processar("12", 0);
        processar("12", 4);
    }

    static void processar(String texto, int divisor) {
        try {
            int n = Integer.parseInt(texto);
            System.out.println(n / divisor);
        } catch (NumberFormatException e) {
            System.out.println("Texto inválido");
        } catch (ArithmeticException e) {
            System.out.println("Conta impossível");
        }
    }
}
