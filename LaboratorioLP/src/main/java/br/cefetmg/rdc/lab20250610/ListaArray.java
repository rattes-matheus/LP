package br.cefetmg.rdc.lab20250610;

public class ListaArray {
    int[] list = new int[10];
    int end = -1;

    public void inserirInicio (int item){
        if (tamanho() == list.length)
            realloc();

        end++;


        for (int i = end - 1, j = end; i >= 0; i--, j--)
            list[j] = list[i];

        list[0] = item;

    }

    public void inserirFim (int item){
        if (tamanho() == list.length)
            realloc();

        end++;

        list[end] = item;

    }

    public boolean inserirPosicao (int item, int posicao){
        if (tamanho() == list.length)
            realloc();


        if (posicao > end + 1 || posicao < 0)
            return false;

        end++;

        for (int i = end - 1, j = end; i >= posicao; i--, j--)
            list[j] = list[i];

        list[posicao] = item;

        return true;
    }

    public Integer removerInicio (){
        if (estaVazia()) return null;

        int tempValue = list[0];

        for (int i = 0, j = i + 1; j <= end; i++, j++)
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
        if (posicao > end || posicao < 0) return null;

        int tempValue = list[posicao];


        for (int i = posicao, j = i + 1; j <= end; i++, j++)
            list[i] = list[j];

        end--;

        return tempValue;
    }

    public Integer obterInicio (){
        if (estaVazia()) return null;

        return list[0];
    }

    public Integer obterFim (){
        if (estaVazia()) return null;

        return list[end];
    }

    public Integer obterPosicao (int posicao){
        if (posicao > end || posicao < 0) return null;

        return list[posicao];
    }

    public int tamanho (){
        return end + 1;
    }

    public boolean estaVazia (){
        return tamanho() == 0;
    }

    public int pesquisar (int item){
        for (int i = 0; i <= end; i++)
            if (list[i] == item)
                return i;
        return -1;
    }

    private void realloc(){
        int[] newList = new int[list.length + 10];

        for (int i = 0; i < list.length; i++){
            newList[i] = list[i];
        }

        list = newList;
    }
}

