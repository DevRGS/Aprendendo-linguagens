// verifica: aula conversoes, exemplo 3 do Markdown (02-conversoes.md)
// saida:
// 9
// -126
public class ComCast {
    public static void main(String[] args) {
        double preco = 9.99;
        int reais = (int) preco;
        System.out.println(reais);

        int valor = 130;
        byte pequeno = (byte) valor;
        System.out.println(pequeno);
    }
}
