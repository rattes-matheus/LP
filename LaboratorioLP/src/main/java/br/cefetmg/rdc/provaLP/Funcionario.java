package br.cefetmg.rdc.provaLP;

public class Funcionario {
    private String nome;
    private String codigo;
    private int pontosBatidos;
    private double[] horas;

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPontosBatidos(int pontosBatidos) {
        this.pontosBatidos = pontosBatidos;
    }

    public void setHoras(double horas[]) {
        this.horas = horas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public int getPontosBatidos(){
        return pontosBatidos;
    }

    public double getHoras(int i){
        return horas[i];
    }
}
