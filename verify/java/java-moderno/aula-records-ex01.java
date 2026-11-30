// verifica: aula records, exemplo 1 do Markdown (05-records.md)
// saida:
// 3
// 4
// Ponto[x=3, y=4]
// true
// false
public class Pontos {
    public static void main(String[] args) {
        Ponto p = new Ponto(3, 4);
        System.out.println(p.x());
        System.out.println(p.y());
        System.out.println(p);
        System.out.println(p.equals(new Ponto(3, 4)));
        System.out.println(p == new Ponto(3, 4));
    }
}

record Ponto(int x, int y) {}
