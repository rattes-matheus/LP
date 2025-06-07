package br.cefetmg.rdc.lab20250603;

import java.util.Scanner;

public class FilaEncadeada {
    No inicio;
    No fim;
    int size;

    void enfileirar (int valor){
        No novo = new No();
        novo.value = valor;
        novo.prox = null;

        if (estaVazia())
            inicio = novo;

        else
            fim.prox = novo;

        fim = novo;

        size++;
    }

    Integer desenfileirar (){
        if (estaVazia()) return null;

        int tempValue = inicio.value;
        inicio = inicio.prox;

        if (inicio == null) fim = null;

        size--;

        return tempValue;
    }

    boolean estaVazia(){
        return inicio == null;
    }

    int tamanho (){
        return size;
    }
}

class No {
    int value;
    No prox;
}


