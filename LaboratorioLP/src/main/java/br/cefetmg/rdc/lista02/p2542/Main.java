package br.cefetmg.rdc.lista02.p2542;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (input.hasNext()) {

            int n = input.nextInt(), marcosCards = input.nextInt(), leoCards = input.nextInt();
            int[][] atributesMarcos = new int[marcosCards][n];
            int[][] atributesLeo = new int[leoCards][n];

            for (int i = 0; i < marcosCards; i++)
                for (int j = 0; j < n; j++)
                    atributesMarcos[i][j] = input.nextInt();

            for (int i = 0; i < leoCards; i++)
                for (int j = 0; j < n; j++)
                    atributesLeo[i][j] = input.nextInt();

            int choiceCardM = input.nextInt(), choiceCardL = input.nextInt(), winnerAtribute = input.nextInt();

            int marcosValue = atributesMarcos[choiceCardM - 1][winnerAtribute - 1];
            int leoValue = atributesLeo[choiceCardL - 1][winnerAtribute - 1];

            if (marcosValue > leoValue)
                System.out.println("Marcos");
            else if (marcosValue < leoValue)
                System.out.println("Leonardo");
            else
                System.out.println("Empate");
        }
    }
}
