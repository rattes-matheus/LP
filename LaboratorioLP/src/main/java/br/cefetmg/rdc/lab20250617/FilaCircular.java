package br.cefetmg.rdc.lab20250617;

public class FilaCircular {
    int[] fila = new int[10];
    int first = 0, end = -1, size = 0;

    public boolean enfileirar(int item){
        if (tamanho() == fila.length) return false;

        end = (end + 1) % fila.length;

        fila[end] = item;
        size++;
        return true;
    }

    public Integer desenfileirar(){
        if (estaVazia()) return null;
        int tempValue = fila[first];

        first = (first + 1) % fila.length;

        size--;
        return tempValue;
    }
    
    public Integer obterNoInicio (){
        if (estaVazia()) 
            return null;
        
        return fila[first];
        
    }

    public int tamanho(){
        return size;
    }

    public boolean estaVazia(){
        return tamanho() == 0;
    }
}
