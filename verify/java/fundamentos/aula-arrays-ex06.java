// verifica: aula arrays, exemplo 6 do Markdown (06-arrays.md)
// saida:
// 4
// 1 2 3 
// 4 5 6
public class Matriz {
    public static void main(String[] args) {
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println(matriz[1][0]);

        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                System.out.print(matriz[linha][coluna] + " ");
            }
            System.out.println();
        }
    }
}
