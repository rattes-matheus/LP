package br.cefetmg.rdc.lab20250513.p1094;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);


        int n = scan.nextInt();
        int quanty;
        double totalCobaias = 0, totalCoelhos = 0, totalRatos = 0, totalSapos = 0;
        char tipo;

        for (int i = 0; i < n; i++){
            quanty = scan.nextInt();
            tipo = scan.next().charAt(0);

            totalCobaias += quanty;

            switch (tipo){
                case'C':
                    totalCoelhos += quanty;
                    break;

                case 'R':
                    totalRatos += quanty;
                    break;
                case 'S':
                    totalSapos += quanty;
                    break;
            }
        }

        double percentCoelhos, percentRatos, percentSapos;

        percentCoelhos = (totalCoelhos / totalCobaias) * 100;
        percentRatos = (totalRatos / totalCobaias) * 100;
        percentSapos = (totalSapos / totalCobaias) * 100;

        System.out.printf("Total: %.0f cobaias\n", totalCobaias);
        System.out.printf("Total de coelhos: %.0f\n", totalCoelhos);
        System.out.printf("Total de ratos: %.0f\n", totalRatos);
        System.out.printf("Total de sapos: %.0f\n", totalSapos);
        System.out.printf("Percentual de coelhos: %.2f %%\n", percentCoelhos);
        System.out.printf("Percentual de ratos: %.2f %%\n", percentRatos);
        System.out.printf("Percentual de sapos: %.2f %%\n", percentSapos);
    }
}

