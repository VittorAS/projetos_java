package estudos_java.modulo00.folha_de_pagamento;

import estudos_java.modulo00.folha_de_pagamento.entidades.Desenvolvedor;
import estudos_java.modulo00.folha_de_pagamento.entidades.Funcionario;
import estudos_java.modulo00.folha_de_pagamento.entidades.Gerente;
import estudos_java.modulo00.folha_de_pagamento.entidades.Vendedor;

import java.util.ArrayList;
import java.util.List;

public class FolhaDePagamento {
    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Desenvolvedor("Anna", 2000.0));
        funcionarios.add(new Desenvolvedor("Bruno", 6000.0));
        funcionarios.add(new Gerente("Fabricio", 3000.0, 250.0));
        funcionarios.add(new Vendedor("Pedro", 2500.0, 5000.0));

        System.out.println("--- Calculo Folha de Pagamento ---");

        for (Funcionario f :  funcionarios) {
            System.out.println("Nome: " + f.getNome());
            System.out.println("Cargo: " + f.getClass().getSimpleName());
            System.out.println("Salario Final: R$ " + f.calcularSalario());
            System.out.println("------------------------");
        }

    }
}
