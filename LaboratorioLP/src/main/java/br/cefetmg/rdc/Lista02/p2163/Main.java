package br.cefetmg.rdc.Lista02.p2163;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt(), m = input.nextInt();
        int[][] mapaSabre = new int[n][m];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                mapaSabre[i][j] = input.nextInt();


        for (int i = 1; i < n - 1; i++){
            for (int j = 1; j < m - 1; j++){
                if (mapaSabre[i][j] == 42 && mapaSabre[i + 1][j] == 7 && mapaSabre[i + 1][j + 1] == 7 && mapaSabre[i][j + 1] == 7
                && mapaSabre[i - 1][j + 1] == 7 && mapaSabre[i - 1][j] == 7 && mapaSabre[i - 1][j - 1] == 7 && mapaSabre[i][j - 1] == 7
                ){
                    System.out.printf("%d %d\n", i + 1, j + 1);

                    System.exit(0);
                }
            }
        }
        System.out.println("0 0");
    }
}
