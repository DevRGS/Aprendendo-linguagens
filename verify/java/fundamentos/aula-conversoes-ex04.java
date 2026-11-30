// verifica: aula conversoes, exemplo 4 do Markdown (02-conversoes.md)
// saida:
// 8.0
// 8.5
public class Media {
    public static void main(String[] args) {
        int soma = 17;
        int quantidade = 2;

        double errada = soma / quantidade;
        double certa = (double) soma / quantidade;

        System.out.println(errada);
        System.out.println(certa);
    }
}
