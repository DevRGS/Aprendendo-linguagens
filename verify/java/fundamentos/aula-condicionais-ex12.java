// verifica: aula condicionais, exemplo 12 do Markdown (04-condicionais.md)
// saida:
// Hello
public class Saudacao {
    public static void main(String[] args) {
        String idioma = "en";
        String saudacao = switch (idioma) {
            case "pt" -> "Olá";
            case "en" -> "Hello";
            case "es" -> "Hola";
            default -> "?";
        };
        System.out.println(saudacao);
    }
}
