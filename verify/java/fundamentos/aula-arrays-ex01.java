// verifica: aula arrays, exemplo 1 do Markdown (06-arrays.md)
// saida:
// Ana
// Caio
// Beatriz
// 3
// Caio
public class Armarios {
    public static void main(String[] args) {
        String[] nomes = {"Ana", "Bia", "Caio"};
        System.out.println(nomes[0]);
        System.out.println(nomes[2]);

        nomes[1] = "Beatriz";
        System.out.println(nomes[1]);

        System.out.println(nomes.length);
        System.out.println(nomes[nomes.length - 1]);
    }
}
