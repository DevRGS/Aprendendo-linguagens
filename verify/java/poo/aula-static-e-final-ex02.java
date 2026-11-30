// verifica: aula static-e-final, exemplo 2 do Markdown (06-static-e-final.md)
// saida:
// 42
// false
// -----
public class Auxiliares {
    public static void main(String[] args) {
        System.out.println(dobro(21));
        System.out.println(ehPar(7));
        mostrarLinha(5);
    }

    static int dobro(int n) {
        return n * 2;
    }

    static boolean ehPar(int n) {
        return n % 2 == 0;
    }

    static void mostrarLinha(int tamanho) {
        for (int i = 0; i < tamanho; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}
