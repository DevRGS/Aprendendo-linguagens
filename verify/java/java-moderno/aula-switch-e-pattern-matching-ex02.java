// verifica: aula switch-e-pattern-matching, exemplo 2 do Markdown (06-switch-e-pattern-matching.md)
// saida:
// Texto longo: JAVA
// Inteiro: 43
// Outra coisa: oi
// Outra coisa: 3.5
public class InstanceofModerno {
    public static void main(String[] args) {
        Object[] coisas = {"Java", 42, "oi", 3.5};
        for (Object obj : coisas) {
            if (obj instanceof String s && s.length() > 3) {
                System.out.println("Texto longo: " + s.toUpperCase());
            } else if (obj instanceof Integer n) {
                System.out.println("Inteiro: " + (n + 1));
            } else {
                System.out.println("Outra coisa: " + obj);
            }
        }
    }
}
