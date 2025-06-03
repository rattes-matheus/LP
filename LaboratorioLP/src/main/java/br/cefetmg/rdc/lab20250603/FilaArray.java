
package br.cefetmg.rdc.lab20250603;

public class FilaArray {
    int[] fila = new int[10];
    int ultimoFila = -1;
    
    void addFila (int x){
        if (tamanho() == fila.length)
            realloc();
        ultimoFila++;
        fila[ultimoFila] = x;
    }
    
    Integer removeFila () {
        if (tamanho() == 0)
            return null;
        
        int tempValue = fila[0];
        
        for(int i = 0, j = i + 1; i < fila.length; i++, j++){
            if (j == fila.length) break;
            fila[i] = fila[j];
        }
        
        ultimoFila--;
        return tempValue;
    }
    
    int tamanho(){
        return ultimoFila + 1;
    }
    
        
    boolean filaVazia (){
        return tamanho() == 0;
    }
    
    private void realloc(){
        int[] newFila = new int[fila.length + 10];
        
        for (int i = 0; i < fila.length; i++){
            newFila[i] = fila[i];
        }
        
        fila = newFila;
    }
}

