// verifica: aula try-catch-finally, exemplo 7 do Markdown (02-try-catch-finally.md)
// saida:
// Ignorado: "x"
// Ignorado: ""
// Soma: 40
public class Somador {
    public static void main(String[] args) {
        String[] entradas = {"10", "x", "25", "", "5"};
        int soma = 0;
        for (String entrada : entradas) {
            try {
                soma += Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ignorado: \"" + entrada + "\"");
            }
        }
        System.out.println("Soma: " + soma);
    }
}
