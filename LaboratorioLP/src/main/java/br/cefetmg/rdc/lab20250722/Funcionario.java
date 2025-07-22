package br.cefetmg.rdc.lab20250722;

public class Funcionario {
    private String codigoFuncionario;
    private String nomeFuncionario;
    private int registroPontos;

    public void setNomeFuncionario(String nomeFuncionario){
        this.nomeFuncionario = nomeFuncionario;
    }
    public void setCodigoFuncionario(String codigoFuncionario){
        this.codigoFuncionario = codigoFuncionario;
    }
    public void setRegistroPontos(int registroPontos){
        this.registroPontos = registroPontos;
    }

    public String getCodigoFuncionario(){
        return codigoFuncionario;
    }
    public String getNomeFuncionario(){
        return nomeFuncionario;
    }
    public int getRegistroPontos(){
        return registroPontos;
    }

}
