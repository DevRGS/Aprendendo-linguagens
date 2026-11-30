// verifica: aula static-e-final, exemplo 1 do Markdown (06-static-e-final.md)
// saida:
// Total: 3
// id de b: 2
// id de c: 3
public class Contagem {
    public static void main(String[] args) {
        Contador a = new Contador();
        Contador b = new Contador();
        Contador c = new Contador();
        System.out.println("Total: " + Contador.total);
        System.out.println("id de b: " + b.id);
        System.out.println("id de c: " + c.id);
    }
}

class Contador {
    static int total = 0;
    int id;

    Contador() {
        total++;
        id = total;
    }
}
