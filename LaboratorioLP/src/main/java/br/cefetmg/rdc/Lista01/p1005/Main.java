package br.cefetmg.rdc.Lista01.p1005;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double num1 = scan.nextDouble();
        double num2 = scan.nextDouble();

        double media = ((num1 * 3.5) + (num2 * 7.5)) / 11;

        System.out.printf("MEDIA = %.5f\n", media);
    }
}