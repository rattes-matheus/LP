package br.cefetmg.rdc.lista01.p1038;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        double valorItem = 0;

        switch (n){
            case 1:
                valorItem = 4.00;
                break;
            case 2:
                valorItem = 4.50;
                break;
            case 3:
                valorItem = 5.00;
                break;
            case 4:
                valorItem = 2.00;
                break;
            case 5:
                valorItem = 1.50;
                break;
            default:
                System.exit(0);
        }

        int quant = scan.nextInt();
        double totalValue = quant * valorItem;

        System.out.printf("Total: R$ %.2f\n", totalValue);
    }
}
