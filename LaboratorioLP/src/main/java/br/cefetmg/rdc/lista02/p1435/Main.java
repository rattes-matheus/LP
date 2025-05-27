package br.cefetmg.rdc.lista02.p1435;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StringBuilder output = new StringBuilder();

        while (true) {
            int ordemMatriz = input.nextInt();
            if (ordemMatriz == 0)
                break;

            int[][] matriz = new int[ordemMatriz][ordemMatriz];

            for (int i = 0; i < ordemMatriz; i++)
                for (int j = 0; j < ordemMatriz; j++)
                    matriz[i][j] = Math.min(Math.min(i, j), Math.min(ordemMatriz - j - 1, ordemMatriz - i - 1)) + 1;


            for (int i = 0; i < ordemMatriz; i++){
                for (int j = 0; j < ordemMatriz; j++) {
                    output.append(String.format("%3d", matriz[i][j]));
                    if (j < ordemMatriz - 1) output.append(" ");
                }
                output.append("\n");
            }
            output.append("\n");
        }
        System.out.print(output.toString());
    }
}
