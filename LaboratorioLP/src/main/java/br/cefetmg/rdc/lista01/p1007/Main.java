package br.cefetmg.rdc.lista01.p1007;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int num1 = scan.nextInt(), num2 = scan.nextInt(), num3 = scan.nextInt(), num4 = scan.nextInt();
        int diff = (num1 * num2) - (num3 * num4);

        System.out.printf("DIFERENCA = %d\n", diff);
    }
}