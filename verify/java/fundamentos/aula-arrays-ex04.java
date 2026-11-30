// verifica: aula arrays, exemplo 4 do Markdown (06-arrays.md)
// saida:
// Posição 0: 6
// Posição 1: 10
// Posição 2: 16
public class Dobrar {
    public static void main(String[] args) {
        int[] valores = {3, 5, 8};
        for (int i = 0; i < valores.length; i++) {
            valores[i] = valores[i] * 2;
            System.out.println("Posição " + i + ": " + valores[i]);
        }
    }
}
