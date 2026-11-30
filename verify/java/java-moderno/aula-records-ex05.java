// verifica: aula records, exemplo 5 do Markdown (05-records.md)
// saida:
// 6.0
// Retangulo[largura=4.0, altura=4.0]
public class Formas {
    public static void main(String[] args) {
        Retangulo r = new Retangulo(2, 3);
        System.out.println(r.area());
        System.out.println(Retangulo.quadrado(4));
    }
}

record Retangulo(double largura, double altura) {
    double area() {
        return largura * altura;
    }

    static Retangulo quadrado(double lado) {
        return new Retangulo(lado, lado);
    }
}
