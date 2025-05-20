package br.cefetmg.rdc.Lista01.p1042;

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int[] arrayNum = new int[3], arrayCopy = new int[3];
        for (int i = 0; i < 3; i++) {
            arrayNum[i] = scan.nextInt();
            arrayCopy[i] = arrayNum[i];
        }

        Arrays.sort(arrayCopy);
        for (int i = 0; i < 3; i++)
            System.out.printf("%d\n", arrayCopy[i]);

        System.out.printf("\n");

        for (int i = 0; i < 3; i++)
            System.out.printf("%d\n", arrayNum[i]);
    }
}
