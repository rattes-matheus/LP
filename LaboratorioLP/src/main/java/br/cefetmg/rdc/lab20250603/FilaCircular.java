package br.cefetmg.rdc.lab20250603;

import java.util.Scanner;

public class FilaCircular {
    int[] fila = new int[10];
    int first = 0, end = -1, size = 0;

    boolean setFila(int value){
        if (sizeFila() == fila.length) return false;

        end = (end + 1) % fila.length;

        fila[end] = value;
        size++;
        return true;
    }

    Integer removeFila(){
        int tempValue = fila[first];

        first = (first + 1) % fila.length;

        size--;
        return tempValue;
    }

    int sizeFila(){
        return size;
    }

    boolean isEmpty(){
        return sizeFila() == 0;
    }
}
