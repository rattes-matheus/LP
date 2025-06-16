package br.cefetmg.rdc.lab20250610;

public class ListaDuplamenteEncadeada {
    No first;
    No end;
    int size = 0;

    public void inserirInicio (int item){
        No no = new No(item);

        no.prox = first;

        if (first != null)
            first.ant = no;

        first = no;

        if (end == null)
            end = no;

        size++;
    }

    public void inserirFim (int item){
        No no = new No(item);

        if(estaVazia())
            inserirInicio(item);

        else {
            end.prox = no;
            no.ant = end;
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

        No no = new No(item);
        No aux = first;

        for(int i = 0; i < posicao - 1; i++)
            aux = aux.prox;

        no.prox = aux.prox;
        no.ant = aux;
        aux.prox.ant = no;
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
        else first.ant = null;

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

        end = end.ant;
        end.prox = null;

        size--;

        return tempValue;
    }

    public Integer removerPosicao (int posicao){
        if (posicao < 0 || posicao >= tamanho()) return null;

        if (posicao == 0) {
            return removerInicio();
        }

        No aux = first;

        for(int i = 0; i < posicao - 1; i++)
            aux = aux.prox;

        No removedNode = aux.prox;
        int tempValue = removedNode.value;

        aux.prox = removedNode.prox;
        aux.ant = removedNode.ant;

        if (removedNode.prox != null) removedNode.prox.ant = aux;
        else end = aux;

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

        No aux = first;

        for(int i = 0; i < posicao; i++)
            aux = aux.prox;

        return aux.value;
    }

    public int pesquisar (int item){
        No aux = first;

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
class No {
    int value;
    No prox;
    No ant;

    No(int value){
        this.value = value;
        this.prox = null;
        this.ant = null;
    }
}

