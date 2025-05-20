package br.cefetmg.rdc.Lista01.p1008;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int number = scan.nextInt();
        int hours = scan.nextInt();
        double salary = scan.nextDouble();

        System.out.printf("NUMBER = %d\nSALARY = U$ %.2f\n", number, hours * salary);
    }
}