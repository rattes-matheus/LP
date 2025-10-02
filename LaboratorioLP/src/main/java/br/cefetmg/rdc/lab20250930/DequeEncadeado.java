
package br.cefetmg.rdc.lab20250930;


public class DequeEncadeado<T> implements Deque<T>  {
    Node first;
    Node end;
    int size = 0;

    class Node {
        T value;
        Node prox;
        Node ant;

        Node (T value) {
            this.value = value;
            this.prox = null;
            this.ant = null;
        }
    }

    public void inserirNoInicio (T item){
        Node no = new Node(item);

        no.prox = first;

        if (first != null)
            first.ant = no;

        first = no;

        if (end == null)
            end = no;

        size++;
    }

    public void inserirNoFim (T item){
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

    public T removerPrimeiro (){
        if(estaVazia()) 
            throw new DequeVazioException();

        T tempValue = first.value;

        first = first.prox;
        size--;

        if (first == null) end = null;
        else first.ant = null;

        return tempValue;
    }

    public T removerUltimo (){
        if (estaVazia()) 
            throw new DequeVazioException();

        T tempValue = end.value;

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

    public T obterPrimeiro (){
        if (estaVazia()) 
            throw new DequeVazioException();
        return first.value;
    }

    public T obterUltimo (){
        if (estaVazia()) 
            throw new DequeVazioException();

        return end.value;
    }

    public T[] mostrarElementos(){
        if (estaVazia())
            throw new DequeVazioException();

        T[] temp = (T[])new Object[size];
        Node no = first;

        for (int i = 0; i < size; i++) {
            temp[i] = no.value;
            no = no.prox;
        }

        return temp;
    }
    
    
    public boolean estaVazia(){
        return tamanho() == 0;
    }

    public int tamanho(){
        return size;
    }
}
