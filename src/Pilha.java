class Pilha {
    private int[] elementos;
    private int topo;

    public Pilha(int capacidade) {
        elementos = new int[capacidade];
        topo = -1;
    }

    public void push(int valor) {
        if (topo < elementos.length - 1) {
            elementos[++topo] = valor;
        } else {
            System.out.println("Pilha cheia!");
        }
    }

    public int pop() {
        if (!isEmpty()) {
            return elementos[topo--];
        }
        throw new RuntimeException("Pilha vazia!");
    }

    public int peek() {
        if (!isEmpty()) {
            return elementos[topo];
        }
        throw new RuntimeException("Pilha vazia!");
    }

    public boolean isEmpty() {
        return topo == -1;
    }
}
