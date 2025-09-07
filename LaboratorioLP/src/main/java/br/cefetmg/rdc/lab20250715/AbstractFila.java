package br.cefetmg.rdc.lab20250715;

public abstract class AbstractFila implements Fila {
    protected int tamanho;

    public AbstractFila(){
        tamanho = 0;
    }
  
    
    @Override
    public boolean estaVazia() {
        return tamanho == 0;
    }

    @Override
    public int tamanho(){
        return tamanho;
    }

}
