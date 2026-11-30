// verifica: aula heranca-e-polimorfismo, exemplo 5 do Markdown (04-heranca-e-polimorfismo.md)
// saida:
// Au
// Au (fininho)
public class SuperMetodo {
    public static void main(String[] args) {
        System.out.println(new Cachorro().som());
        System.out.println(new Filhote().som());
    }
}

class Cachorro {
    String som() {
        return "Au";
    }
}

class Filhote extends Cachorro {
    @Override
    String som() {
        return super.som() + " (fininho)";
    }
}
