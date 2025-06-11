package br.cefetmg.rdc.lab20250610;

public class ListaEncadeada {
    Node end;
    Node first;
    int size = 0;

    public void inserirInicio (int item){
        Node no = new Node(item);

        no.prox = first;
        first = no;

        if (end == null)
            end = no;

        size++;
    }

    public void inserirFim (int item){
        Node no = new Node(item);

        if(estaVazia())
            inserirInicio(item);

        else {
            end.prox = no;
            end = no;
            size++;
        }
    }

    public boolean inserirPosicao (int item, int posicao){
        if(posicao < 0 || posicao > size) return false;

        if (posicao == 0) {
            inserirInicio(item);
            return true;
        }
        if (posicao == size) {
            inserirFim(item);
            return true;
        }

        Node no = new Node(item);
        Node aux = first;

        for(int i = 0; i < posicao - 1; i++)
            aux = aux.prox;

        no.prox = aux.prox;
        aux.prox = no;

        size++;
        return true;
    }

    public Integer removerInicio (){
        if(estaVazia()) return null;

        int tempValue = first.value;

        first = first.prox;
        size--;

        if (first == null) end = null;

        return tempValue;
    }

    public Integer removerFim (){
        if (estaVazia()) return null;

        int tempValue = end.value;

        if (tamanho() == 1) {
            end = null;
            first = null;
            return tempValue;
        }

        Node aux = first;

        for(int i = 0; i < tamanho() - 2; i++)
            aux = aux.prox;

        end = aux;
        end.prox = null;
        size--;

        return tempValue;
    }

    public Integer removerPosicao (int posicao){
        if (posicao < 0 || posicao >= tamanho()) return null;

        if (posicao == 0) {
            return removerInicio();
        }

        Node aux = first;

        for(int i = 0; i < posicao - 1; i++)
            aux = aux.prox;

        Node removedNode = aux.prox;
        int tempValue = removedNode.value;

        aux.prox = removedNode.prox;

        if (removedNode == end) end = aux;

        size--;
        return tempValue;
    }

    public Integer obterInicio (){
        if (estaVazia()) return null;
        return first.value;
    }

    public Integer obterFim (){
        if (estaVazia()) return null;

        return end.value;
    }

    public Integer obterPosicao (int posicao){
        if (posicao >= size || posicao < 0) return null;

        Node aux = first;

        for(int i = 0; i < posicao; i++)
            aux = aux.prox;

        return aux.value;
    }

    public int pesquisar (int item){
        Node aux = first;

        for (int i = 0; i < tamanho(); i++) {
            if (item == aux.value)
                return i;
            aux = aux.prox;
        }

        return -1;
    }

    public int tamanho(){
        return size;
    }

    public boolean estaVazia(){
        return tamanho() == 0;
    }
}

class Node {
    int value;
    Node prox;

    Node (int value) {
        this.value = value;
        this.prox = null;
    }
}

