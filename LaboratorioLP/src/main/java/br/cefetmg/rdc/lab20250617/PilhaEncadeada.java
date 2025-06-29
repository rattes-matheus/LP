
package br.cefetmg.rdc.lab20250617;

public class PilhaEncadeada implements Pilha{
    NodePilha top;
    int size = 0;

    static class NodePilha {
        int value;
        NodePilha prox;

        NodePilha(int value) {
            this.value = value;
            this.prox = null;
        }
    }

    public void empilhar(int item) {
        NodePilha node = new NodePilha(item);

        node.prox = top;
        top = node;
        size++;
    }


    public Integer desempilhar() {
        if (estaVazia())
            return null;

        int tempValue = top.value;

        top = top.prox;
        size--;

        return tempValue;
    }


    public Integer obterNoTopo() {
        if (estaVazia())
            return null;

        return top.value;
    }


    public boolean estaVazia() {
        return size == 0;
    }


    public int tamanho() {
        return size;
    }
}


