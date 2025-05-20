package br.cefetmg.rdc.Lista02.p3142;

import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String tabela;

        while ((tabela = br.readLine()) != null) {
            int numColuna = 0;

            for (int i = 0; i < tabela.length(); i++) {
                char caracter = tabela.charAt(i);
                numColuna = numColuna * 26 + (1 + caracter - 'A');
            }

            if (numColuna > 16384 || numColuna < 1)
                System.out.println("Essa coluna nao existe Tobias!");
            else
                System.out.println(numColuna);
        }
    }
}
