package br.cefetmg.rdc.Lista02.p2318;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int somaMagica = 0, somaTotal = 0;

        for (int i = 0; i < 3; i++) {
            int somaMagicaTemp = 0;
            boolean temZero = false;
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = input.nextInt();
                if (matriz[i][j] == 0) temZero = true;
                somaMagicaTemp += matriz[i][j];
                somaTotal += matriz[i][j];
            }
            if (!temZero)
                somaMagica = somaMagicaTemp;
        }

        if (matriz[0][2] == 0 && matriz[1][1] == 0 && matriz[2][0] == 0 || matriz[0][0] == 0 && matriz[1][1] == 0 && matriz[2][2] == 0){
            somaMagica = somaTotal / 2;
        }

        if (somaMagica == 0) {
            for (int i = 0; i < 3; i++) {
                int somaMagicaTemp = 0;
                boolean temZero = false;
                for (int j = 0; j < 3; j++) {
                    if (matriz[j][i] == 0) temZero = true;
                    somaMagicaTemp += matriz[j][i];
                }
                if (!temZero) {
                    somaMagica = somaMagicaTemp;
                    break;
                }
            }
        }

        if (somaMagica == 0) {
            int somaMagicaTemp = 0;
            boolean temZero = false;
            for (int i = 0; i < 3; i++) {
                if (matriz[i][i] == 0) temZero = true;
                somaMagicaTemp += matriz[i][i];
            }
            if (!temZero)
                somaMagica = somaMagicaTemp;
        }

        if (somaMagica == 0) {
            int somaMagicaTemp = 0;
            boolean temZero = false;
            for (int i = 0; i < 3; i++) {
                if (matriz[i][2 - i] == 0) temZero = true;
                somaMagicaTemp += matriz[i][2 - i];
            }
            if (!temZero)
                somaMagica = somaMagicaTemp;
        }

        for (int i = 0; i < 3; i++) {
            int somaLinhaTemp = matriz[i][0] + matriz[i][1] + matriz[i][2];
            long quantZeros = Arrays.stream(matriz[i]).filter(x -> x == 0).count();
            int numEcontrado;

            if (somaLinhaTemp == 0) somaLinhaTemp = somaMagica / 3;
            else if (matriz[i][0] == 0 && matriz[i][1] == 0) somaLinhaTemp = (somaMagica - matriz[i][2]) / 2;
            else somaLinhaTemp = somaMagica - somaLinhaTemp;

            numEcontrado = somaLinhaTemp;

            for (int j = 0; j < 3; j++)
                if (matriz[i][j] == 0) {
                    if (quantZeros == 1) matriz[i][j] = numEcontrado;
                    else {
                        int somaColunasTemp = matriz[0][j] + matriz[1][j] + matriz[2][j];
                        matriz[i][j] = somaMagica - somaColunasTemp;
                    }
                }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j]);
                if (j != 2)
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
