package br.cefetmg.rdc.Lista01.p1010;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double total = 0;

        for (int i = 0; i < 2; i++){
            int code = scan.nextInt();
            int quant = scan.nextInt();
            double price = scan.nextDouble();
            total += quant * price;
        }

        System.out.printf("VALOR A PAGAR: R$ %.2f\n", total);
    }
}