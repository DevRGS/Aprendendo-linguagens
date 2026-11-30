// verifica: aula operadores, exemplo 4 do Markdown (03-operadores.md)
// saida:
// 240.0
// Olá, mundo
public class Saldo {
    public static void main(String[] args) {
        double saldo = 100;
        saldo += 50;
        saldo -= 30;
        saldo *= 2;
        System.out.println(saldo);

        String frase = "Olá";
        frase += ", mundo";
        System.out.println(frase);
    }
}
