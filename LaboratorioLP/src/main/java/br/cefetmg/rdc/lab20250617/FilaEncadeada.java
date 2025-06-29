package br.cefetmg.rdc.lab20250617;

public class FilaEncadeada {
    NodeFila first;
    NodeFila end;
    int size = 0;


    static class NodeFila {
        int value;
        NodeFila prox;

        NodeFila (int value){
            this.value = value;
            this.prox = null;

        }
    }

    public void enfileirar (int valor){
        NodeFila novo = new NodeFila(valor);
        novo.value = valor;
        novo.prox = null;

        if (estaVazia())
            first = novo;

        else
            end.prox = novo;

        end = novo;

        size++;
    }

    public Integer desenfileirar (){
        if (estaVazia()) return null;

        int tempValue = first.value;
        first = first.prox;

        if (first == null) end = null;

        size--;

        return tempValue;
    }
    
    public Integer obterNoInicio (){
        if (estaVazia()) 
            return null;
        
        return first.value;
        
    }
    
    

    public boolean estaVazia(){
        return first == null;
    }

    public int tamanho (){
        return size;
    }

}



