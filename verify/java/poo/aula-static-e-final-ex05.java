// verifica: aula static-e-final, exemplo 5 do Markdown (06-static-e-final.md)
// saida:
// [10, 2, 3]
import java.util.Arrays;

public class ReferenciaFinal {
    public static void main(String[] args) {
        final int[] numeros = {1, 2, 3};
        numeros[0] = 10;
        System.out.println(Arrays.toString(numeros));
    }
}
