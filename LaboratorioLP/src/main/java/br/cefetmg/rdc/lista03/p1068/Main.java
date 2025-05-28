package br.cefetmg.rdc.lista03.p1068;

import java.util.Scanner;

class Pilha {
    char[] parenteses;
    int topo;

    void inicializa(int tamanho) {
        parenteses = new char[tamanho];
        topo = 0;
    }

    void empilha(char caracter) {
        parenteses[topo] = caracter;
        topo++;
    }

    char desempilha() {
        if (topo > 0)
            topo--;

        return parenteses[topo];
    }

    void esvaziaPilha(){
        for (int i = 0; i < parenteses.length; i++)
            desempilha();
    }

    int getTamanho() {
        return topo;
    }

    boolean pilhaVazia() {
        return getTamanho() == 0;
    }

    char getTopo(){
        return parenteses[topo];
    }
}



public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (input.hasNext()) {
            String expressao = input.nextLine();

            Pilha pilha = new Pilha();
            pilha.inicializa(expressao.length());

            boolean expressaoCorreta = true;

            for (int i = 0; i < expressao.length(); i++) {
                char caracter = expressao.charAt(i);

                if (caracter == '('){
                    pilha.empilha(caracter);
                }
                else if (caracter == ')'){
                    if (pilha.topo == 0){
                        expressaoCorreta = false;
                        break;
                    }
                    else
                        pilha.desempilha();
                }
            }
            if (pilha.topo != 0)
                expressaoCorreta = false;


            if (expressaoCorreta) System.out.println("correct");
            else System.out.println("incorrect");
        }
    }
}
