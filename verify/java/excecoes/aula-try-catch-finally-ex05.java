// verifica: aula try-catch-finally, exemplo 5 do Markdown (02-try-catch-finally.md)
// saida:
// ACD
public class Finally {
    public static void main(String[] args) {
        int zero = 0;
        try {
            System.out.print("A");
            int x = 10 / zero;
            System.out.print("B");
        } catch (ArithmeticException e) {
            System.out.print("C");
        } finally {
            System.out.print("D");
        }
        System.out.println();
    }
}
