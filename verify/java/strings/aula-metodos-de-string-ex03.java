// verifica: aula metodos-de-string, exemplo 3 do Markdown (02-metodos-de-string.md)
// saida:
// 3
// Bia
// Ana, Bia, Caio
public class DividirJuntar {
    public static void main(String[] args) {
        String linha = "Ana;Bia;Caio";
        String[] partes = linha.split(";");
        System.out.println(partes.length);
        System.out.println(partes[1]);

        String junto = String.join(", ", partes);
        System.out.println(junto);
    }
}
