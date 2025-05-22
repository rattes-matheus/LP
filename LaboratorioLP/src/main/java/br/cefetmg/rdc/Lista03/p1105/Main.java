package br.cefetmg.rdc.Lista03.p1105;

import java.util.Scanner;

class Banco {
    int[] saldosBancarios;
    int numBancos;

    void inicializa(int quantBancos){
        numBancos = quantBancos;
        saldosBancarios = new int[numBancos + 1];
    }

    void setSaldos(int[] saldos){
        for (int i = 1; i <= numBancos; i++){
            saldosBancarios[i] = saldos[i - 1];
        }
    }

    void addSaldo(int banco, int valor){
        saldosBancarios[banco] += valor;
    }

    void removeSaldo(int banco, int valor){
        saldosBancarios[banco] -= valor;
    }

    boolean verificaSaldo(){
        for (int i = 1; i <= numBancos; i++)
            if (saldosBancarios[i] < 0) return false;

        return true;
    }
}

class Debenture {
    int devedor;
    int credor;
    int valor;

    void setSaldo(int d, int c, int v) {
        devedor = d;
        credor = c;
        valor = v;
    }

    void atualizaSaldos(Banco banco) {
        banco.addSaldo(credor, valor);
        banco.removeSaldo(devedor, valor);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while(true) {
            int b = input.nextInt(), n = input.nextInt();

            if (b == 0 && n == 0) break;

            int[] saldos = new int[b];
            for (int i = 0; i < b; i++) saldos[i] = input.nextInt();

            Banco banco = new Banco();
            banco.inicializa(b);
            banco.setSaldos(saldos);


            for (int i = 0; i < n; i++) {
                int devedor = input.nextInt(), credor = input.nextInt(), valor = input.nextInt();

                Debenture deb = new Debenture();
                deb.setSaldo(devedor, credor, valor);
                deb.atualizaSaldos(banco);
            }

            if (banco.verificaSaldo()) System.out.println("S");
            else System.out.println("N");
        }
    }
}
