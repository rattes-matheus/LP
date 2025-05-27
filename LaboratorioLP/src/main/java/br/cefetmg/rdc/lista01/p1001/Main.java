package br.cefetmg.rdc.lista01.p1001;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int num1 = scan.nextInt();
        int num2 = scan.nextInt();

        int num3 = num1 + num2;

        System.out.println("X = " + num3);
    }
}
