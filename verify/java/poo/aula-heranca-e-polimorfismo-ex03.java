// verifica: aula heranca-e-polimorfismo, exemplo 3 do Markdown (04-heranca-e-polimorfismo.md)
// erro-contem: method does not override or implement a method from a supertype
// espera: erro-de-compilacao
public class ErroOverride {
    public static void main(String[] args) {
        System.out.println(new Cachorro().som());
    }
}

class Animal {
    String som() {
        return "...";
    }
}

class Cachorro extends Animal {
    @Override
    String Som() {
        return "Au";
    }
}
