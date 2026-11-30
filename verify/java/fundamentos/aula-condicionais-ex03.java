// verifica: aula condicionais, exemplo 3 do Markdown (04-condicionais.md)
// saida:
// B
public class Conceito {
    public static void main(String[] args) {
        int nota = 85;
        if (nota >= 90) {
            System.out.println("A");
        } else if (nota >= 70) {
            System.out.println("B");
        } else {
            System.out.println("C");
        }
    }
}
