package br.cefetmg.rdc.Lista03.p1068;

import java.util.Scanner;

class conteudoString {
    String texto;

    void amazernaString(String expressao) {
        texto = expressao;
    }

    String getTexto() {
        return texto;
    }
}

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

    void desempilha() {
        if (topo > 0)
            topo--;
    }
}



public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (input.hasNext()) {
            String expressao = input.nextLine();
            conteudoString conteudo = new conteudoString();
            conteudo.amazernaString(expressao);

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
