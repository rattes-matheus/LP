package br.cefetmg.rdc.lab20250715;

public class FilaCircular extends AbstractFila {
    private Object[] fila;
    private int first, end;

    public FilaCircular(){
        first = 0;
        end = -1;
        tamanho = 0;
        fila = new Object[10];
    }

    @Override
    public void enfileirar(Object item){
        if (tamanho() == fila.length) return;

        end = (end + 1) % fila.length;

        fila[end] = item;
        tamanho++;
    }

    @Override
    public Object desenfileirar(){
        if (estaVazia()) return null;
        Object tempValue = fila[first];

        first = (first + 1) % fila.length;

        tamanho--;
        return tempValue;
    }

    @Override
    public Object obterNoInicio (){
        if (estaVazia())
            return null;

        return fila[first];
    }
}