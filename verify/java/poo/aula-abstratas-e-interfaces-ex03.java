// verifica: aula abstratas-e-interfaces, exemplo 3 do Markdown (05-abstratas-e-interfaces.md)
// erro-contem: Triangulo is not abstract and does not override abstract method area() in Forma
// espera: erro-de-compilacao
public class Esquecido {
    public static void main(String[] args) {
        System.out.println("nunca chega aqui");
    }
}

abstract class Forma {
    abstract double area();
}

class Triangulo extends Forma {
}
