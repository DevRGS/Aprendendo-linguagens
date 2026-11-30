// verifica: aula stringbuilder, exemplo 1 do Markdown (03-stringbuilder.md)
// saida:
// [1 2 3]
public class Montador {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 3; i++) {
            sb.append(i).append(" ");
        }
        String resultado = sb.toString().trim();
        System.out.println("[" + resultado + "]");
    }
}
