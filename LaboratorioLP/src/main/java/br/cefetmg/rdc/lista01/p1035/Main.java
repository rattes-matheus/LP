package br.cefetmg.rdc.lista01.p1035;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int num1 = scan.nextInt(), num2 = scan.nextInt(), num3 = scan.nextInt(), num4 = scan.nextInt();

        if (num2 > num3 && num4 > num1 && num3 + num4 > num1 + num2 && num3 > 0 && num4 > 0 && num1 % 2 == 0) {
            System.out.println("Valores aceitos");
        }
        else {
            System.out.println("Valores nao aceitos");
        }
    }
}
