package br.cefetmg.rdc.lab20250513.p1105;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true){
            int bancos = input.nextInt();
            int debentures = input.nextInt();

            if (bancos == 0 || debentures == 0) break;

            int[] creditosBancos = new int[bancos + 1];

            for (int i = 1; i <= bancos; i++) creditosBancos[i] = input.nextInt();

            for (int i = 0; i < debentures; i++){
                int devedor = input.nextInt();
                int credor = input.nextInt();
                int valor = input.nextInt();

                creditosBancos[devedor] -= valor;
                creditosBancos[credor] += valor;

            }

            boolean saldosPositivos = true;

            for (int i = 1; i <= bancos; i++){
                if (creditosBancos[i] < 0) {
                    saldosPositivos = false;
                    break;
                }
            }

            if (saldosPositivos) System.out.println("S");
            else System.out.println("N");
        }
    }
}
