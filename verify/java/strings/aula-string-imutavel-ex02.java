// verifica: aula string-imutavel, exemplo 2 do Markdown (01-string-imutavel.md)
// saida:
// false
// true
public class Comparar {
    public static void main(String[] args) {
        String a = "java";
        String b = new String("java");

        System.out.println(a == b);
        System.out.println(a.equals(b));
    }
}
