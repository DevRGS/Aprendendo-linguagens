// verifica: aula arrays, exemplo 8 do Markdown (06-arrays.md)
// saida:
// [99, 2, 3]
// [99, 2, 3]
import java.util.Arrays;

public class MesmaReferencia {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = a;
        b[0] = 99;
        System.out.println(Arrays.toString(a));

        int[] c = Arrays.copyOf(a, a.length);
        c[0] = 0;
        System.out.println(Arrays.toString(a));
    }
}
