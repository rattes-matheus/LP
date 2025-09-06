package br.cefetmg.rdc.provaLP;

public class CalculaSalarioBruto implements SalarioBruto {
    private Funcionario funcionario = new Funcionario();

    public double calculaSalario(double horasTrabalhadas){
        return horasTrabalhadas * 100;
    }

    public double calculaSalarioComHorasExtras (double salarioBruto, double horasExtras){
        return salarioBruto + (horasExtras * 150);
    }

    public double calculaValorDasHorasExtras (double horasExtras){
        return horasExtras * 150;
    }
}
