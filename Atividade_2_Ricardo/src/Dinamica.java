class No{
    int valor;
    No prox;

    public No(int valor){
        this.valor = valor;
        this.prox = null;
    }
}

class Dinamica{
    private No topo;
    public Dinamica(){
        this.topo = null;
    }

    public boolean vazia(){
        return topo == null;
    }

    public void empilhar(int valor){
        No novo = new No(valor);
        novo.prox = topo;
        topo = novo;
    }

    public Integer desempilhar(){
        if(vazia()){
            System.out.println("Erro: Pilha esta vazia!");
            return null;
        }
        int valor = topo.valor;
        topo = topo.prox;
        return valor;
    }

    public Integer topo(){
        if(vazia()){
            System.out.println("Erro: Pilha etsa vazia!");
            return null;
        }
        return topo.valor;
    }

    public int tamanho(){
        int count = 0;
        No atual = topo;

        while(atual != null){
            count++;
            atual = atual.prox;
        }

        return count;
    }

    public void exibir(){
        if(vazia()) {
            System.out.println("Pilha vazia!");
            return;
        }

        No atual = topo;
        System.out.print("Pilha: ");

        while(atual != null){
            System.out.print(atual.valor + " ");
            atual = atual.prox;
        }
        System.out.println();
    }
}