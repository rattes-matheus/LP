package br.cefetmg.rdc.lista03.p1042;

import java.util.Arrays;
import java.util.Scanner;

class ArmazenarNumeros {
    int[] valores = new int[3];

    void setValue (int a, int b, int c) {
        valores[0] = a;
        valores[1] = b;
        valores[2] = c;
    }

    int[] originalValue(){
        return valores;
    }
}

class OrdenarNumeros {
    int[] valores = new int[3];

    void setValue (int a, int b, int c) {
        valores[0] = a;
        valores[1] = b;
        valores[2] = c;
    }

    int[] ordenedValues () {
        int[] valoresOrdenados = new int[3];
        for (int i = 0; i < 3; i++) valoresOrdenados[i] = valores[i];

        Arrays.sort(valoresOrdenados);
        return valoresOrdenados;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num1 = input.nextInt(), num2 = input.nextInt(), num3 = input.nextInt();
        ArmazenarNumeros valores = new ArmazenarNumeros();
        valores.setValue (num1, num2, num3);

        int[] valoresOriginais = valores.originalValue();

        OrdenarNumeros ordenador = new OrdenarNumeros();
        ordenador.setValue (num1, num2, num3);

        int[] valoresOrdenados = ordenador.ordenedValues();

        for (int i = 0; i < 3; i++) System.out.println(valoresOrdenados[i]);
        System.out.println();
        for (int i = 0; i < 3; i++) System.out.println(valoresOriginais[i]);
    }
}
