package estudos_java.modulo00.folha_de_pagamento.entidades;

public class Desenvolvedor extends Funcionario{

    public Desenvolvedor(String nome, Double salarioBase){
        super(nome, salarioBase);
    }

    @Override
    public double calcularSalario(){
        return getSalarioBase();
    }
}
