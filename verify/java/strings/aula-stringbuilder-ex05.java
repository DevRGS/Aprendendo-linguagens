// verifica: aula stringbuilder, exemplo 5 do Markdown (03-stringbuilder.md)
// saida:
// arara: true
// java: false
public class Palindromo {
    public static void main(String[] args) {
        System.out.println("arara: " + ehPalindromo("arara"));
        System.out.println("java: " + ehPalindromo("java"));
    }

    static boolean ehPalindromo(String palavra) {
        String invertida = new StringBuilder(palavra).reverse().toString();
        return palavra.equals(invertida);
    }
}
