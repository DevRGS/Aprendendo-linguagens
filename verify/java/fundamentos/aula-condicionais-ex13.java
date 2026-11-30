// verifica: aula condicionais, exemplo 13 do Markdown (04-condicionais.md)
// saida:
// Ingresso: R$ 12
public class Ingresso {
    public static void main(String[] args) {
        int idade = 65;
        int preco;
        if (idade <= 12) {
            preco = 10;
        } else if (idade <= 59) {
            preco = 25;
        } else {
            preco = 12;
        }
        System.out.println("Ingresso: R$ " + preco);
    }
}
