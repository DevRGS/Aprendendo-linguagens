// verifica: aula string-imutavel, exemplo 1 do Markdown (01-string-imutavel.md)
// saida:
// java
// JAVA
public class Imutavel {
    public static void main(String[] args) {
        String s = "java";
        s.toUpperCase();
        System.out.println(s);

        s = s.toUpperCase();
        System.out.println(s);
    }
}
