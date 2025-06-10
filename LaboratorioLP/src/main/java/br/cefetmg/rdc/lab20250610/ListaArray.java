
package br.cefetmg.rdc.lab20250610;

public class ListaArray {
    int[] list = new int[10];
    int end = -1;
    
    public void inserirInicio (int item){
        if (end + 1 == tamanho() - 1)
            realloc();
        
        end++;
        
        
        for (int i = end - 1, j = end; i > 0; i--, j--)
            list[j] = list[i];
        
        list[0] = item;
        
    }
    
    public void inserirFim (int item){
        if (end + 1 == tamanho() - 1)
            realloc();
        
        end++;
        
        list[end] = item;
        
    }
    
    public boolean inserirPosicao (int item, int posicao){
        if (end + 1 == tamanho() - 1)
            realloc();
       
        
        if (posicao > end + 2 || posicao < 0)
            return false;
            
        end++;
        
        for (int i = end - 1, j = end; i > posicao; i--, j--) 
            list[j] = list[i];
        
        list[posicao] = item;
        
        return true;
    }
    
    public Integer removerInicio (){
        if (estaVazia()) return null;
        
        int tempValue = list[0];
        
        for (int i = 0, j = i + 1; i < 9; i++) 
            list[i] = list[j];
        
        end--;
        
        return tempValue;
    }
    
    public Integer removerFim (){
        if (estaVazia()) return null;
        
        int tempValue = list[end];
        
        end--;
        
        return tempValue;
    }
    
    public Integer removerPosicao (int posicao){
        
    }
    
    public Integer obterInicio (){
        
    }
    
    public Integer obterFim (){
        
    }
    
    public Integer obterPosicao (int posicao){
        
    }
    
    public int tamanho (){
        return end + 1;
    }
    
    public boolean estaVazia (){
        return tamanho() == 0;
    }
    
    private void realloc(){
        int[] newList = new int[list.length + 10];
        
        for (int i = 0; i < list.length; i++){
            newList[i] = list[i];
        }
        
        list = newList;
    }
}
