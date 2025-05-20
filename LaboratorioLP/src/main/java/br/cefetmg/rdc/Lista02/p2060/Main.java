package br.cefetmg.rdc.Lista02.p2060;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt(), mult2, mult3, mult4, mult5;
        int num;

        mult2 = mult3 = mult4 = mult5 = 0;

        for (int i = 0; i < n; i++) {
            num = input.nextInt();

            if (num % 2 == 0)
                mult2++;
            if (num % 3 == 0)
                mult3++;
            if (num % 4 == 0)
                mult4++;
            if (num % 5 == 0)
                mult5++;
        }

        System.out.printf("%d Multiplo(s) de 2\n", mult2);
        System.out.printf("%d Multiplo(s) de 3\n", mult3);
        System.out.printf("%d Multiplo(s) de 4\n", mult4);
        System.out.printf("%d Multiplo(s) de 5\n", mult5);
    }
}
