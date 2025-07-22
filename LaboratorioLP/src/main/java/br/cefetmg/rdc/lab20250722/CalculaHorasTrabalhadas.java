package br.cefetmg.rdc.lab20250722;

public class CalculaHorasTrabalhadas implements CalculaHoras {
    private Funcionario funcionario;
    private FolhaDePagamento folhaDePagamento;
    private double somaHorasNormais;
    private double somaHorasTotais;
    private double horasExtras;
    CalculaHorasTrabalhadas (Funcionario funcionario, FolhaDePagamento folhaDePagamento){
        this.funcionario = funcionario;
        this.folhaDePagamento = folhaDePagamento;
        this.somaHorasTotais = 0;
    }
    public void setSomaHorasNormais(){
        somaHorasNormais = funcionario.getRegistroPontos() * 8;
    }
    public void setSomaHorasTotais (){
        for (int i = 0; i < funcionario.getRegistroPontos(); i++)
            somaHorasTotais += folhaDePagamento.getHorasTrabalhadas()[i];

    }
    public void setHorasExtras(){
        horasExtras = getSomaHorasTotais() - getSomaHorasNormais();
    }
    public double getSomaHorasNormais(){
        return somaHorasNormais;
    }
    public double getSomaHorasTotais(){
        return somaHorasTotais;
    }
    public double getHorasExtras(){
        return horasExtras;
    }
}

