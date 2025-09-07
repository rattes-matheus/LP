package br.cefetmg.rdc.lab20250722;

public class CalculaDescontos {
    CalculaSalario.CalculaSalarioComHorasExtras salario;
    double salarioComHorasExtras;
    CalculaDescontos (CalculaSalario.CalculaSalarioComHorasExtras salario){
        this.salario = salario;
        salarioComHorasExtras = salario.getSalarioComHorasExtras();
    }

    class DescontoINSS extends AbstractDescontos{

        public void setDescontoPorcentagem() {
            if (salarioInicial <= 1212) descontoEmPorcentagem = 7.5;
            else if (salarioInicial > 1212 && salarioInicial <= 2427.35) descontoEmPorcentagem = 9;
            else if (salarioInicial > 2427.35 && salarioInicial <= 3641.03) descontoEmPorcentagem = 12;
            else if (salarioInicial > 3641.03 && salarioInicial <= 7087.22) descontoEmPorcentagem = 14;
        }
    }
    class DescontoIRPF extends AbstractDescontos {
        public void setSalarioInicial (){
            salarioInicial = salarioComDesconto;
        }

        public void setDescontoPorcentagem() {
            if (salarioInicial > 1903.98 && salarioInicial <= 2826.65) descontoEmPorcentagem = 7.5;
            else if (salarioInicial > 2826.65 && salarioInicial <= 3751.05) descontoEmPorcentagem = 15;
            else if (salarioInicial > 3751.05 && salarioInicial <= 4664.68) descontoEmPorcentagem = 22.5;
            else if (salarioInicial > 4664.68) salarioInicial = 27.5;
        }
    }
}
