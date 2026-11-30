// verifica: aula lacos, exemplo 8 do Markdown (05-lacos.md)
// saida:
// 02
public class BreakContinue {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            if (i == 1) {
                continue;
            }
            if (i == 3) {
                break;
            }
            System.out.print(i);
        }
        System.out.println();
    }
}
