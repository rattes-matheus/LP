package br.cefetmg.rdc.provaLP;

public abstract class AbstractDescontos implements SalarioLiquido {
    double salarioInicial;
    double desconto;

    public void setSalarioInicial(double salarioInicial) {
        this.salarioInicial = salarioInicial;
    }
}
