// verifica: aula stringbuilder, exemplo 2 do Markdown (03-stringbuilder.md)
// saida:
// Java!
// Oi, Java!
// Oi, Java
// avaJ ,iO
public class Operacoes {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");
        sb.append("!");
        System.out.println(sb);

        sb.insert(0, "Oi, ");
        System.out.println(sb);

        sb.deleteCharAt(sb.length() - 1);
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
    }
}
