package br.cefetmg.rdc.lista01.p1006;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double num1 = scan.nextDouble(), num2 = scan.nextDouble(), num3 = scan.nextDouble();
        double media = ((num1 * 2) + (num2 * 3) + (num3 * 5)) / 10;

        System.out.printf("MEDIA = %.1f\n", media);
    }
}

