// verifica: aula condicionais, exemplo 1 do Markdown (04-condicionais.md)
// saida:
// Frete: R$ 15
// Obrigado pela compra!
public class Frete {
    public static void main(String[] args) {
        double total = 80.0;
        if (total < 100) {
            System.out.println("Frete: R$ 15");
        }
        System.out.println("Obrigado pela compra!");
    }
}
