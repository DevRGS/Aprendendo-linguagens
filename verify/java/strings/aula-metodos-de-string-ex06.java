// verifica: aula metodos-de-string, exemplo 6 do Markdown (02-metodos-de-string.md)
// saida:
// M.D.S.S.
public class Iniciais {
    public static void main(String[] args) {
        String nome = "maria da silva santos";
        String iniciais = "";
        for (String palavra : nome.split(" ")) {
            iniciais += palavra.charAt(0) + ".";
        }
        System.out.println(iniciais.toUpperCase());
    }
}
