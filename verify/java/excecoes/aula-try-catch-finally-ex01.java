// verifica: aula try-catch-finally, exemplo 1 do Markdown (02-try-catch-finally.md)
// saida:
// Não é um número: For input string: "12a"
// O programa continua.
public class Conversao {
    public static void main(String[] args) {
        String texto = "12a";
        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Número: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Não é um número: " + e.getMessage());
        }
        System.out.println("O programa continua.");
    }
}
