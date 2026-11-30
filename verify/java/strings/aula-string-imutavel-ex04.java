// verifica: aula string-imutavel, exemplo 4 do Markdown (01-string-imutavel.md)
// saida:
// true
// 0
// true
public class Ordem {
    public static void main(String[] args) {
        System.out.println("abc".compareTo("abd") < 0);
        System.out.println("abc".compareTo("abc"));
        System.out.println("b".compareTo("a") > 0);
    }
}
