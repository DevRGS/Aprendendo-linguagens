// verifica: aula string-imutavel, exemplo 3 do Markdown (01-string-imutavel.md)
// saida:
// java
// false
// true
public class PoolDeStrings {
    public static void main(String[] args) {
        String inicio = "ja";
        String montada = inicio + "va";

        System.out.println(montada);
        System.out.println(montada == "java");
        System.out.println(montada.equals("java"));
    }
}
