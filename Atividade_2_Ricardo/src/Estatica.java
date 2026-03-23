class Estatica{
    private int topo;
    private int capacidade;
    private int[] dados;

    public Estatica(int capacidade) {
        this.capacidade = capacidade;
        this.dados = new int[capacidade];
        this.topo = -1;
    }

    public boolean vazia() {
        return topo == -1;
    }

    public boolean cheia() {
        return topo == capacidade - 1;
    }

    public boolean empilhar(int valor) {
        if(cheia()){
            System.out.println("Erro: Pilha esta cheia!");
            return false;
        }
        topo++;
        dados[topo] = valor;
        return true;
    }

    public Integer desempilhar() {
        if (vazia()) {
            System.out.println("Erro: Pilha esta vazia!");
            return null;
        }
        int valor = dados[topo];
        topo--;
        return valor;
    }

    public Integer topo() {
        if (vazia()) {
            System.out.println("Erro: Pilha esta vazia!");
            return null;
        }
        return dados[topo];
    }

    public int tamanho() {
        return topo + 1;
    }

    public void exibir() {
        if (vazia()) {
            System.out.println("Pilha esta vazia!");
            return;
        }

        System.out.print("Pilha: ");
        for (int i = topo; i >= 0; i--) {
            System.out.print(dados[i] + " ");
        }
        System.out.println();
    }
}