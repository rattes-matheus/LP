package br.cefetmg.rdc.provaLP;

public class Descontos {
    public static class DescontoIPRF extends AbstractDescontos {

        public void calculaDesconto() {
            if (salarioInicial >= 1903.99 && salarioInicial <= 2826.65) desconto = (salarioInicial * 7.5 / 100) - 142.80;
            else if (salarioInicial > 2826.65 && salarioInicial <= 3751.05) desconto = (salarioInicial * 15 / 100) - 354.80;
            else if (salarioInicial > 3751.05 && salarioInicial <= 4664.68) desconto = (salarioInicial * 22.5 / 100) - 636.13;
            else if (salarioInicial > 4664.68) desconto = (salarioInicial * 27.5 / 100) - 869.36;
        }

        public double getSalarioComDesconto(){
            return salarioInicial - desconto;
        }
    }

    public static class DescontoINSS extends AbstractDescontos {

        public void calculaDesconto () {
            if(salarioInicial <= 1212) desconto = 7.5;
            else if (salarioInicial > 1212 && salarioInicial <= 2427.35) desconto = 9;
            else if (salarioInicial > 2427.35 && salarioInicial <= 3641.03) desconto = 12;
            else if (salarioInicial > 3641.03 && salarioInicial <= 7087.22) desconto = 15;
        }

        public double getSalarioComDesconto(){
            return salarioInicial - (salarioInicial * desconto / 100);
        }
    }
}
