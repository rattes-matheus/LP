package br.cefetmg.rdc.lab20250722;

public class CalculaSalario {
    private CalculaHorasTrabalhadas horasTrabalhadas;

    CalculaSalario (CalculaHorasTrabalhadas horasTrabalhadas){
        this.horasTrabalhadas = horasTrabalhadas;
    }
    class CalculaSalarioBruto{
        public double getSalarioBruto() {
            return horasTrabalhadas.getSomaHorasNormais() * 100;
        }
    }
    class CalculaSalarioComHorasExtras extends CalculaSalarioBruto{
        public double getSalarioComHorasExtras(){
            return  getSalarioBruto() + (horasTrabalhadas.getHorasExtras() * 150);
        }
    }
}
