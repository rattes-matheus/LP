
package br.cefetmg.rdc.lab20251007;

public class Dicionario<T, K> {
    private Keys<T, K>[] dicionario;
    private int last;

    private static class Keys<T, K> {
        T tipo;
        K key;

        Keys(T tipo, K key) {
            this.tipo = tipo;
            this.key = key;
        }
    }

    public Dicionario() {
        this.dicionario = (Keys<T, K>[]) new Keys[10];
        this.last = -1;
    }
    
    void inserir(T tipo, K key){
        if (obter(key) != null)
            throw new IllegalArgumentException("[ERRO] Dado já existe!");
        
        if (tamanho() == dicionario.length)
            realloc();
        
        last++;
        dicionario[last] = new Keys(tipo, key);
    }
    
    T remover (K key) {
       
        for(int i = 0; i < tamanho(); i++)
            if(dicionario[i].key.equals(key)){
                T tempValue = dicionario[i].tipo;
                
                for (int j = i; j < tamanho() - 1; j++) {
                    dicionario[j] = dicionario[j + 1];
                }
                
                last--;
                return tempValue;
            }
        
        throw new IllegalArgumentException("[ERRO] Chave não encontrada!");
    }
    
    public T obter(K key){      
        for (int i = 0; i < tamanho(); i++) 
            if (dicionario[i].key.equals(key))
                return dicionario[i].tipo;
        
        return null;
    }
   
    
    int tamanho(){
        return last + 1;
    }
    
        
    boolean estaVazia (){
        return tamanho() == 0;
    }
    
    private void realloc() {
        Keys<T, K>[] newDicionario = (Keys<T, K>[]) new Keys[dicionario.length + 10];
        
        for (int i = 0; i < tamanho(); i++) 
            newDicionario[i] = dicionario[i];
        
        dicionario = newDicionario;
    }
}
