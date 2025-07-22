package br.cefetmg.rdc.lab20250722;

public class FolhaDePagamento {
    private Funcionario funcionario;
    private int horasTrabalhadas[];
    private String data[];
    FolhaDePagamento (Funcionario funcionario){
        this.funcionario = funcionario;
    }
    public void setHorasTrabalhadas(int[] horasTrabalhadas){
        this.horasTrabalhadas = horasTrabalhadas;
    }
    public void setData(String[] data){
        this.data = data;
    }
    public int[] getHorasTrabalhadas(){
        return horasTrabalhadas;
    }
    public  String[] getData(){
        return data;
    }
}
