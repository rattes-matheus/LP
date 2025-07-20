package br.cefetmg.rdc.lab20250715;

public class FilaEncadeada extends AbstractFila{
    private NodeFila first;
    private NodeFila end;

    static class NodeFila {
        Object value;
        NodeFila prox;

        NodeFila (Object value){
            this.value = value;
            this.prox = null;

        }
    }

    @Override
    public void enfileirar (Object valor){
        NodeFila novo = new NodeFila(valor);
        novo.value = valor;
        novo.prox = null;

        if (estaVazia())
            first = novo;

        else
            end.prox = novo;

        end = novo;

        tamanho++;
    }

    @Override
    public Object desenfileirar (){
        if (estaVazia()) return null;

        Object tempValue = first.value;
        first = first.prox;

        if (first == null) end = null;

        tamanho--;

        return tempValue;
    }

    @Override
    public Object obterNoInicio (){
        if (estaVazia())
            return null;

        return first.value;

    }
}
