
package br.cefetmg.rdc.lab20250617;

public class DequeEncadeado {
    Node first;
    Node end;
    int size = 0;

    class Node {
        int value;
        Node prox;
        Node ant;

        Node (int value) {
            this.value = value;
            this.prox = null;
            this.ant = null;
        }
    }

    public void inserirNoInicio (int item){
        Node no = new Node(item);

        no.prox = first;

        if (first != null)
            first.ant = no;

        first = no;

        if (end == null)
            end = no;

        size++;
    }

    public void inserirNoFim (int item){
        if(estaVazia()) {
            inserirNoInicio(item);
            return;
        }

        Node no = new Node(item);

        end.prox = no;
        no.ant = end;
        end = no;
        size++;

    }

    public Integer removerPrimeiro (){
        if(estaVazia()) return null;

        int tempValue = first.value;

        first = first.prox;
        size--;

        if (first == null) end = null;
        else first.ant = null;

        return tempValue;
    }

    public Integer removerUltimo (){
        if (estaVazia()) return null;

        int tempValue = end.value;

        if (tamanho() == 1) {
            end = null;
            first = null;
            size--;
            return tempValue;
        }

        end = end.ant;
        end.prox = null;

        size--;

        return tempValue;
    }

    public Integer obterPrimeiro (){
        if (estaVazia()) return null;
        return first.value;
    }

    public Integer obterUltimo (){
        if (estaVazia()) return null;

        return end.value;
    }
    
    
    public boolean estaVazia(){
        return tamanho() == 0;
    }

    public int tamanho(){
        return size;
    }
}