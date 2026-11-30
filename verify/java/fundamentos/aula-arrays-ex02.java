// verifica: aula arrays, exemplo 2 do Markdown (06-arrays.md)
// espera: excecao ArrayIndexOutOfBoundsException
public class ForaDoLimite {
    public static void main(String[] args) {
        int[] numeros = new int[5];
        numeros[5] = 10;
    }
}
