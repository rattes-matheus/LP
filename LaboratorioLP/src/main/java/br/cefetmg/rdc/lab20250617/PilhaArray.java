package br.cefetmg.rdc.lab20250617;

public class PilhaArray implements Pilha{
    int[] pilha = new int[10];
    int top = -1;
    int size = 0; 

    public void empilhar(int item) {
        if (tamanho() == pilha.length)
            realloc();
        
        top++;
        
        pilha[top] = item;
    }


    public Integer desempilhar() {
        if (estaVazia()) 
            return null;
        
        int tempValue = pilha[top];
        
        top--;
        
        return tempValue;
    }


    public Integer obterNoTopo() {
        if (estaVazia()) 
            return null;
        
        return pilha[top];
    }


    public boolean estaVazia() {
        if (tamanho() == 0) 
            return true;
        else 
            return false; 
    }


    public int tamanho() {
        return top + 1;
    }
    
    private void realloc(){
        int[] newPilha = new int[pilha.length + 10];
        
        for (int i = 0; i < pilha.length; i++){
            newPilha[i] = pilha[i];
        }
        
        pilha = newPilha;
    }
}


