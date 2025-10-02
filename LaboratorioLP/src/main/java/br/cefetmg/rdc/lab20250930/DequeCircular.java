package br.cefetmg.rdc.lab20250930;

public class DequeCircular<T> implements Deque<T> {
    private T[] deque;
    private int size;
    private int first, end;

    DequeCircular() {
        deque = (T[]) new Object[10];
        size = 0;
        first = 0;
        end = 0;
    }

    public void inserirNoInicio(T item) {
        if (tamanho() == deque.length )
            throw new IllegalStateException("Deque cheia");

        first = (first - 1 + deque.length) % deque.length;
        deque[first] = item;
        size++;
    }


    public void inserirNoFim(T item) {
        if (tamanho() == deque.length )
            throw new IllegalStateException("Deque cheia");;

        deque[end] = item;
        end = (end + 1) % deque.length;
        size++;
    }


    public T removerPrimeiro() {
        if (estaVazia())
            throw new DequeVazioException();

        T tempValue = deque[first];

        first = (first + 1) % deque.length;

        size--;
        return tempValue;
    }


    public T removerUltimo() {
        if (estaVazia())
            throw new DequeVazioException();

        end = (end - 1 + deque.length) % deque.length;

        T tempValue = deque[end];

        size--;
        return tempValue;
    }


    public T obterPrimeiro() {
        if (estaVazia())
            throw new DequeVazioException();

        return deque[first];
    }


    public T obterUltimo() {
        if (estaVazia())
            throw new DequeVazioException();;

        int last = (end - 1 + deque.length) % deque.length;
        return deque[last];
    }

    public T[] mostrarElementos(){
        if (estaVazia())
            throw new DequeVazioException();

        T[] temp = (T[])new Object[size];



        for (int i = 0; i < size; i++) {
            int tempI = (first + i) % deque.length;
            temp[i] = deque[tempI];
        }

        return temp;
    }


    public boolean estaVazia(){ return size == 0; }


    public int tamanho() { return size; }
}


