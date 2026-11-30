// verifica: aula metodos-de-string, exemplo 5 do Markdown (02-metodos-de-string.md)
// saida:
// 8.46
// 8,46
import java.util.Locale;

public class FormatarFixo {
    public static void main(String[] args) {
        System.out.println(String.format(Locale.US, "%.2f", 8.456));
        System.out.println(String.format(Locale.forLanguageTag("pt-BR"), "%.2f", 8.456));
    }
}
