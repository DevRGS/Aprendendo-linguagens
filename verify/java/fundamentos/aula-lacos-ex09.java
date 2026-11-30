// verifica: aula lacos, exemplo 9 do Markdown (05-lacos.md)
// saida:
// 1	2	3	
// 2	4	6	
// 3	6	9
public class Tabuada {
    public static void main(String[] args) {
        for (int linha = 1; linha <= 3; linha++) {
            for (int coluna = 1; coluna <= 3; coluna++) {
                System.out.print(linha * coluna + "\t");
            }
            System.out.println();
        }
    }
}
