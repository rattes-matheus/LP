package br.cefetmg.rdc.lab20250722;

//Prova A

import java.util.Scanner;

import br.cefetmg.rdc.lab20250715.FilaEncadeada;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numeroFuncionarios = input.nextInt();

        FilaEncadeada[] fila = new FilaEncadeada[numeroFuncionarios];

        for (int i = 0; i < numeroFuncionarios; i++){
            String funcionario = input.nextLine();

            fila[i].enfileirar(funcionario);
        }
    }
}
