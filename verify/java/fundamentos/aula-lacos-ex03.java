// verifica: aula lacos, exemplo 3 do Markdown (05-lacos.md)
// saida:
// 0 1 2 3 4 
// 10 7 4 1 
// 2 4 6 8 10
public class Variacoes {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 10; i >= 1; i -= 3) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 2; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
