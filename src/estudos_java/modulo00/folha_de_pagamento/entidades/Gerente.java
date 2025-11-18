package estudos_java.modulo00.folha_de_pagamento.entidades;



public class Gerente extends Funcionario{

    private Double bonus;

    public Gerente(String nome, Double salarioBase, Double bonus) {
        super(nome, salarioBase);
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + this.bonus;
    }

    // Getters e Setters para Gerente

    public Double getBonus(){
        return this.bonus;
    }
    public void setBonus(Double bonus){
        this.bonus = bonus;
    }
}
