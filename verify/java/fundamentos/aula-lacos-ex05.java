// verifica: aula lacos, exemplo 5 do Markdown (05-lacos.md)
// saida:
// 6
public class Soma {
    public static void main(String[] args) {
        int soma = 0;
        for (int i = 1; i <= 3; i++) {
            soma += i;
        }
        System.out.println(soma);
    }
}
