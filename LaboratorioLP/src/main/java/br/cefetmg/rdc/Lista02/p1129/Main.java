package br.cefetmg.rdc.Lista02.p1129;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            int n = input.nextInt();
            if (n == 0) System.exit(0);

            for (int i = 0; i < n; i++) {
                int[] notas = new int[5];
                int existe = 0;

                for (int j = 0; j < 5; j++) {
                    notas[j] = input.nextInt();

                    if (notas[j] <= 127) {
                        existe++;
                    }
                }
                if (existe == 1) {
                    if (notas[0] <= 127)
                        System.out.println("A");
                    else if (notas[1] <= 127)
                        System.out.println("B");
                    else if (notas[2] <= 127)
                        System.out.println("C");
                    else if (notas[3] <= 127)
                        System.out.println("D");
                    else if (notas[4] <= 127)
                        System.out.println("E");
                } else
                    System.out.println("*");
            }
        }
    }
}
