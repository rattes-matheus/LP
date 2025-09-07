package br.cefetmg.rdc.lab20250722;

public abstract class AbstractDescontos implements Descontos {
    double salarioInicial;

    double descontoEmPorcentagem;
    double valorDesconto;
    double salarioComDesconto;

    public void setDescontoPorcentagem() {
    }
    public void setValorComDesconto(){
        valorDesconto = salarioInicial * descontoEmPorcentagem / 100;
    }
    public void setSalarioComDesconto(){
        salarioComDesconto = salarioInicial - valorDesconto;
    }
    public double getDescontoPorcentagem(){
        return descontoEmPorcentagem;
    }

    public double getValorComDesconto(){
        return valorDesconto;
    }

    public double getSalarioComDesconto(){
        return salarioComDesconto;
    }
}
