package br.cefetmg.rdc.lab20250902;

public class ListaEncadeada implements Lista {
    Node end;
    Node first;
    int size = 0;

    @Override
    public void inserirInicio (Object item){
        Node no = new Node(item);

        no.prox = first;
        first = no;

        if (end == null)
            end = no;

        size++;
    }

    @Override
    public void inserirFim (Object item){
        Node no = new Node(item);

        if(estaVazia())
            inserirInicio(item);

        else {
            end.prox = no;
            end = no;
            size++;
        }
    }

    @Override
    public void inserirPosicao (int posicao, Object item){
        if(posicao < 0 || posicao > size)
            throw new IndexOutOfBoundsException("Posição inválida: " + posicao);

        if (posicao == 0) {
            inserirInicio(item);
        }
        if (posicao == size) {
            inserirFim(item);
        }

        else {
            Node no = new Node(item);
            Node aux = first;

            for (int i = 0; i < posicao - 1; i++)
                aux = aux.prox;

            no.prox = aux.prox;
            aux.prox = no;

            size++;
        }
    }

    @Override
    public Object removerInicio (){
        if(estaVazia())
            throw new IllegalStateException("Lista vazia");

        Object tempValue = first.value;

        first = first.prox;
        size--;

        if (first == null) end = null;

        return tempValue;
    }

    @Override
    public Object removerFim (){
        if (estaVazia())
            throw new IllegalStateException("Lista vazia");

        Object tempValue = end.value;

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

    @Override
    public Object removerPosicao (int posicao){
        if (estaVazia())
            throw new IllegalStateException("Lista vazia");

        if (posicao < 0 || posicao >= tamanho())
            throw new IndexOutOfBoundsException("Posição inválida: " + posicao);

        if (posicao == 0) {
            return removerInicio();
        }
        else {
            Node aux = first;

            for (int i = 0; i < posicao - 1; i++)
                aux = aux.prox;

            Node removedNode = aux.prox;
            Object tempValue = removedNode.value;

            aux.prox = removedNode.prox;

            if (removedNode == end) end = aux;

            size--;
            return tempValue;
        }
    }

    @Override
    public Object obterInicio (){
        if (estaVazia()) throw new IllegalStateException("Lista vazia");
        return first.value;
    }

    @Override
    public Object obterFim (){
        if (estaVazia()) throw new IllegalStateException("Lista vazia");

        return end.value;
    }

    @Override
    public Object obterPosicao (int posicao){
        if (estaVazia())
            throw new IllegalStateException("Lista vazia");

        if (posicao >= size || posicao < 0)
            throw new IndexOutOfBoundsException("Posição inválida: " + posicao);


        Node aux = first;

        for(int i = 0; i < posicao; i++)
            aux = aux.prox;

        return aux.value;
    }

    @Override
    public int pesquisar (Object item){
        Node aux = first;

        for (int i = 0; i < tamanho(); i++) {
            if (item == aux.value)
                return i;
            aux = aux.prox;
        }

        return -1;
    }

    @Override
    public int tamanho(){
        return size;
    }

    @Override
    public boolean estaVazia(){
        return tamanho() == 0;
    }
}

class Node {
    Object value;
    Node prox;

    Node (Object value) {
        this.value = value;
        this.prox = null;
    }
}

