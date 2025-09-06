package br.cefetmg.rdc.lab20250902;

public class ListaArray implements Lista{
    Object[] list = new Object[10];
    int end = -1;

    @Override
    public void inserirInicio (Object item){

            if (tamanho() == list.length)
                realloc();

            end++;


            for (int i = end - 1, j = end; i >= 0; i--, j--)
                list[j] = list[i];

            list[0] = item;
    }

    @Override
    public void inserirFim (Object item){
            if (tamanho() == list.length)
                realloc();

            end++;

            list[end] = item;
    }

    @Override
    public void inserirPosicao (int posicao, Object item){
            if (posicao > end + 1 || posicao < 0)
                throw new IndexOutOfBoundsException("Posição inválida: " + posicao);

            if (tamanho() == list.length)
                realloc();

            end++;

            for (int i = end - 1, j = end; i >= posicao; i--, j--)
                list[j] = list[i];

            list[posicao] = item;
    }

    @Override
    public Object removerInicio (){
        if (estaVazia())
            throw new IllegalStateException("Lista vazia");

        Object tempValue = list[0];

        for (int i = 0, j = i + 1; j <= end; i++, j++)
            list[i] = list[j];

        end--;

        return tempValue;
    }

    @Override
    public Object removerFim (){
        if (estaVazia())
            throw new IllegalStateException("Lista vazia");;

        Object tempValue = list[end];

        end--;

        return tempValue;
    }

    @Override
    public Object removerPosicao (int posicao){
        if (estaVazia())
            throw new IllegalStateException("Lista vazia");

        if (posicao > end || posicao < 0)
            throw new IndexOutOfBoundsException("Posição inválida: " + posicao);

        Object tempValue = list[posicao];


        for (int i = posicao, j = i + 1; j <= end; i++, j++)
            list[i] = list[j];

        end--;

        return tempValue;
    }

    @Override
    public Object obterInicio (){
        if (estaVazia())
            throw new IllegalStateException("Lista vazia");

        return list[0];
    }

    @Override
    public Object obterFim (){
        if (estaVazia())
            throw new IllegalStateException("Lista vazia");;

        return list[end];
    }

    @Override
    public Object obterPosicao (int posicao){
        if (estaVazia())
            throw new IllegalStateException("Lista vazia");

        if (posicao > end || posicao < 0)
            throw new IndexOutOfBoundsException("Posição inválida: " + posicao);



        return list[posicao];
    }

    @Override
    public int tamanho (){
        return end + 1;
    }

    @Override
    public boolean estaVazia (){
        return tamanho() == 0;
    }

    @Override
    public int pesquisar (Object item){
        for (int i = 0; i <= end; i++)
            if (list[i] == item)
                return i;
        return -1;
    }

    private void realloc(){
        Object[] newList = new Object[list.length + 10];

        for (int i = 0; i < list.length; i++){
            newList[i] = list[i];
        }

        list = newList;
    }
}
