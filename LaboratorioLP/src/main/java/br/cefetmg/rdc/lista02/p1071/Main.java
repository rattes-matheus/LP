package br.cefetmg.rdc.lista02.p1071;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1 = input.nextInt(), num2 = input.nextInt();
        int somaImpar = 0;
        int maior = 0, menor = 0;

        if (num1 > num2) {
            maior = num1;
            menor = num2;
        }
        else {
            maior = num2;
            menor = num1;
        }

        for (int i = menor + 1; i < maior; i++){
            if (i % 2 == 1 || i % 2 == -1)
                somaImpar += i;
        }

        System.out.printf("%d\n", somaImpar);
    }
}
