// verifica: aula arrays, exemplo 9 do Markdown (06-arrays.md)
// saida:
// Menor: 19
// Dias acima de 24: 3
public class Temperaturas {
    public static void main(String[] args) {
        int[] temperaturas = {22, 25, 19, 30, 27};
        int menor = temperaturas[0];
        int dias = 0;
        for (int t : temperaturas) {
            if (t < menor) {
                menor = t;
            }
            if (t > 24) {
                dias++;
            }
        }
        System.out.println("Menor: " + menor);
        System.out.println("Dias acima de 24: " + dias);
    }
}
