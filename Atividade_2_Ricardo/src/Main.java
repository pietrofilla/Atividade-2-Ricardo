public class Main{
    public static void main(String[] args){
        System.out.println("PILHA ESTÁTICA");
        Estatica e = new Estatica(5);

        e.empilhar(1);
        e.empilhar(2);
        e.empilhar(3);

        e.exibir();

        System.out.println("Topo: " + e.topo());
        System.out.println("Tamanho: " + e.tamanho());

        System.out.println("Desempilhado: " + e.desempilhar());
        e.exibir();

        e.empilhar(4);
        e.empilhar(5);
        e.empilhar(6);

        e.exibir();

        while(!e.vazia()) {
            System.out.println("Removendo: " + e.desempilhar());
        }

        e.desempilhar();

        System.out.println("\nPILHA DINÂMICA");
        Dinamica d = new Dinamica();

        d.empilhar(1);
        d.empilhar(2);
        d.empilhar(3);

        d.exibir();

        System.out.println("Topo: " + d.topo());
        System.out.println("Tamanho: " + d.tamanho());

        System.out.println("Desempilhado: " + d.desempilhar());
        d.exibir();

        d.empilhar(4);
        d.empilhar(5);
        d.empilhar(6);

        d.exibir();

        while (!d.vazia()){
            System.out.println("Removendo: " + d.desempilhar());
        }

        d.desempilhar();
    }
}