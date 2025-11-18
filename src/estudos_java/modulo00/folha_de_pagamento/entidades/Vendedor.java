package estudos_java.modulo00.folha_de_pagamento.entidades;

public class Vendedor extends Funcionario{
    private Double comissao;

    public Vendedor(String nome, Double salarioBase, Double comissao){
        super(nome, salarioBase);
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario(){
        return getSalarioBase() + this.comissao;
    }

    //Getter e Setter para Vendedor

    public Double getComissao(){
        return this.comissao;
    }
    public void setComissao(Double comissao){
        this.comissao = comissao;
    }
}
