package br.cefetmg.rdc.lab20250617;

public class DequeCircular {                                                                
    int[] deque = new int[10];
    int size = 0;
    int first = 0, end = 0;

    public void inserirNoInicio(int item) {
        if (tamanho() == deque.length ) return;
        
        first = (first - 1 + deque.length) % deque.length;
        deque[first] = item;
        size++;
    }


    public void inserirNoFim(int item) {
        if (tamanho() == deque.length ) return;
        
        deque[end] = item;
        end = (end + 1) % deque.length;
        size++;
    }


    public Integer removerPrimeiro() {
        if (estaVazia()) return null;
        
        int tempValue = deque[first];

        first = (first + 1) % deque.length;

        size--;
        return tempValue;
    }


    public Integer removerUltimo() {
        if (estaVazia()) return null;
        
        end = (end - 1 + deque.length) % deque.length;
        
        int tempValue = deque[end];
        
        size--;
        return tempValue;
    }


    public Integer obterPrimeiro() {
        if (estaVazia()) 
            return null;
        return deque[first];
    }


    public Integer obterUltimo() {
        if (estaVazia()) 
            return null;
        
        int last = (end - 1 + deque.length) % deque.length;
        return deque[last];
    }


    public boolean estaVazia() {
        if (tamanho() == 0)
            return true;
        return false;
    }


    public int tamanho() {
        return size;
    }
    
}


