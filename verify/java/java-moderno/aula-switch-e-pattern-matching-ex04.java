// verifica: aula switch-e-pattern-matching, exemplo 4 do Markdown (06-switch-e-pattern-matching.md)
// erro-contem: this case label is dominated by a preceding case label
// espera: erro-de-compilacao
public class Dominado {
    public static void main(String[] args) {
        System.out.println(descrever("oi"));
    }

    static String descrever(Object o) {
        return switch (o) {
            case CharSequence cs -> "texto";
            case String s -> "string";
            default -> "outro";
        };
    }
}
