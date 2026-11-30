// verifica: aula heranca-e-polimorfismo, exemplo 2 do Markdown (04-heranca-e-polimorfismo.md)
// saida:
// ABC
public class Ordem {
    public static void main(String[] args) {
        new C();
        System.out.println();
    }
}

class A {
    A() { System.out.print("A"); }
}

class B extends A {
    B() { System.out.print("B"); }
}

class C extends B {
    C() { System.out.print("C"); }
}
