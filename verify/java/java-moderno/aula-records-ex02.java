// verifica: aula records, exemplo 2 do Markdown (05-records.md)
// erro-contem: x has private access in Ponto
// espera: erro-de-compilacao
public class Imutavel {
    public static void main(String[] args) {
        Ponto p = new Ponto(3, 4);
        p.x = 10;
    }
}

record Ponto(int x, int y) {}
