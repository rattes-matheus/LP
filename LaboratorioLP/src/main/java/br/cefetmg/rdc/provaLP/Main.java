package br.cefetmg.rdc.provaLP;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int numeroDeFuncionarios = input.nextInt();

        Funcionario[] funcionarios = new Funcionario[numeroDeFuncionarios];

        for (int i = 0; i < numeroDeFuncionarios; i++) {
            String codigoFuncionario = input.nextLine();
            String nomeFuncionario = input.nextLine();

            funcionarios[i].setNome(nomeFuncionario);
            funcionarios[i].setCodigo(codigoFuncionario);

            int marcacoesDePontos = input.nextInt();
        }
    }
}
