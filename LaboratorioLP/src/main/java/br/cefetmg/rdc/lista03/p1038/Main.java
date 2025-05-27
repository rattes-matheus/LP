package br.cefetmg.rdc.lista03.p1038;

import java.util.Scanner;

class Lanche {
    int codigo;
    String especificacao;
    double preco;

    void setValores (int cod, String espec, double p){
        codigo = cod;
        especificacao = espec;
        preco = p;
    }
}

class Cardapio {
    Lanche[] item;

    void inicializaCardapio(){
        item = new Lanche[5];
        item[0] = new Lanche();
        item[0].setValores(1, "Cachorro quente", 4.0);

        item[1] = new Lanche();
        item[1].setValores(2, "X-Salada", 4.50);

        item[2] = new Lanche();
        item[2].setValores(3, "X-Bacon", 5.0);

        item[3] = new Lanche();
        item[3].setValores(4, "Torrada simples", 2.0);

        item[4] = new Lanche();
        item[4].setValores(5, "Refrigerante", 1.5);

    }
}

class Pedido {
    Lanche lanche;
    int quant;
    double calculaValor(int quant, double p){
        return quant * p;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Cardapio card = new Cardapio();
        card.inicializaCardapio();

        int lanche = input.nextInt();

        Lanche lancheEscolhido = new Lanche();
        lancheEscolhido.setValores(card.item[lanche - 1].codigo, card.item[lanche - 1].especificacao, card.item[lanche - 1].preco);

        Pedido pedido = new Pedido();
        pedido.quant = input.nextInt();

        double valorFinal = pedido.calculaValor(pedido.quant, lancheEscolhido.preco);

        System.out.printf("Total: R$ %.2f\n", valorFinal);
    }
}