package br.cefetmg.rdc.provaLP;

public interface SalarioBruto {
    public double calculaSalario (double horasTrabalhadas);

    public double calculaSalarioComHorasExtras (double salarioBruto, double horasExtras);

    public double calculaValorDasHorasExtras (double horasExtras);
}
