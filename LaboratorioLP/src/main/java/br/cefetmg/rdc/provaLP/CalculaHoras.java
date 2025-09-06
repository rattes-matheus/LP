package br.cefetmg.rdc.provaLP;

public class CalculaHoras {
    Funcionario funcionario = new Funcionario();

    public double calculaHorasTrabalhadas (){
        return funcionario.getPontosBatidos() * 8;
    }

    public double calculaHorasExtras(double horasTrabalhadas){
        int somaHorasTrabalhadas = 0;

        for (int i = 0; i < funcionario.getPontosBatidos(); i++) {
            somaHorasTrabalhadas += funcionario.getHoras(i);
        }

        return horasTrabalhadas - somaHorasTrabalhadas;
    }
}
