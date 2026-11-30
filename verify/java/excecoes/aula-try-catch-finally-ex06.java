// verifica: aula try-catch-finally, exemplo 6 do Markdown (02-try-catch-finally.md)
// saida:
// F1
public class FinallyReturn {
    public static void main(String[] args) {
        System.out.println(teste());
    }

    static int teste() {
        try {
            return 1;
        } finally {
            System.out.print("F");
        }
    }
}
