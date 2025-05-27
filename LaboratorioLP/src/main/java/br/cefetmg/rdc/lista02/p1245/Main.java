package br.cefetmg.rdc.lista02.p1245;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (input.hasNext()) {
            int n = input.nextInt();
            int[] numeroBota = new int[n];
            char[] ladoBota = new char[n];
            boolean[] botaUsada = new boolean[n];
            int quantBotas = 0;

            for (int i = 0; i < n; i++) {
                numeroBota[i] = input.nextInt();
                ladoBota[i] = input.next().charAt(0);
            }

            for (int i = 0; i < n; i++)
                for (int j = i + 1; j < n; j++)
                    if (numeroBota[i] == numeroBota[j] && ladoBota[i] != ladoBota[j] && !botaUsada[i] && !botaUsada[j]) {
                        quantBotas++;
                        botaUsada[i] = true;
                        botaUsada[j] = true;
                    }

            System.out.printf("%d\n", quantBotas);
        }
    }
}
