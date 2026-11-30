// verifica: aula try-catch-finally, exemplo 3 do Markdown (02-try-catch-finally.md)
// erro-contem: exception ArithmeticException has already been caught
// espera: erro-de-compilacao
public class OrdemErrada {
    public static void main(String[] args) {
        int zero = 0;
        try {
            System.out.println(10 / zero);
        } catch (Exception e) {
            System.out.println("geral");
        } catch (ArithmeticException e) {
            System.out.println("divisão");
        }
    }
}
