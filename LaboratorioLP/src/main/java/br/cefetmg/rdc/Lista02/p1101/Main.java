package br.cefetmg.rdc.Lista02.p1101;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int m = input.nextInt(), n = input.nextInt();
        while (m != 0 || n != 0) {
            int min, max, somaNum = 0;

            if (m <= 0 || n <= 0)
                System.exit(0);

            if (m > n) {
                max = m;
                min = n;
            } else {
                max = n;
                min = m;
            }

            for (int i = min; i <= max; i++) {
                System.out.printf("%d ", i);
                somaNum += i;
            }
            System.out.printf("Sum=%d\n", somaNum);
            m = input.nextInt();
            n = input.nextInt();
        }
    }
}

