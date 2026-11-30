// verifica: aula conversoes, exemplo 7 do Markdown (02-conversoes.md)
// espera: excecao NumberFormatException
public class TextoInvalido {
    public static void main(String[] args) {
        int valor = Integer.parseInt("abc");
        System.out.println(valor);
    }
}
