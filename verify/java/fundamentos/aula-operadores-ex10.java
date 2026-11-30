// verifica: aula operadores, exemplo 10 do Markdown (03-operadores.md)
// saida:
// 7 é ímpar
public class ParOuImpar {
    public static void main(String[] args) {
        int numero = 7;
        String tipo = (numero % 2 == 0) ? "par" : "ímpar";
        System.out.println(numero + " é " + tipo);
    }
}
