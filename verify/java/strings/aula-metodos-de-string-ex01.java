// verifica: aula metodos-de-string, exemplo 1 do Markdown (02-metodos-de-string.md)
// saida:
// Vogais: 6
public class Vogais {
    public static void main(String[] args) {
        String frase = "Programar em Java";
        int vogais = 0;
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if ("aeiouAEIOU".indexOf(c) >= 0) {
                vogais++;
            }
        }
        System.out.println("Vogais: " + vogais);
    }
}
