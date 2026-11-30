// verifica: aula lacos, exemplo 10 do Markdown (05-lacos.md)
// saida:
// Soma dos pares: 2550
public class SomaPares {
    public static void main(String[] args) {
        int soma = 0;
        for (int i = 2; i <= 100; i += 2) {
            soma += i;
        }
        System.out.println("Soma dos pares: " + soma);
    }
}
