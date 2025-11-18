package estudos_java.modulo00.folha_de_pagamento.entidades;

public abstract class Funcionario {
    private String nome;
    private Double salarioBase;

    public Funcionario(String nome, Double salarioBase){
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    // Getters e Setters para Nome
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    // Getters e Setters para Salario
    public Double getSalarioBase(){
        return this.salarioBase;
    }
    public void setSalarioBase(Double salarioBase){
        this.salarioBase = salarioBase;
    }


}
