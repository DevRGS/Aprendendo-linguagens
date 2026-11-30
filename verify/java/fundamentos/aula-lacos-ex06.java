// verifica: aula lacos, exemplo 6 do Markdown (05-lacos.md)
// saida:
// Rodou com n = 10
public class PeloMenosUmaVez {
    public static void main(String[] args) {
        int n = 10;
        do {
            System.out.println("Rodou com n = " + n);
            n++;
        } while (n < 5);
    }
}
