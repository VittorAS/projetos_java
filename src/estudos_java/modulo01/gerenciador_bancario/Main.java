package estudos_java.modulo01.gerenciador_bancario;

import estudos_java.modulo01.gerenciador_bancario.sistema.ContaBancaria;
import estudos_java.modulo01.gerenciador_bancario.sistema.SaldoInsuficienteException;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(1200.0);

        System.out.println("--- Teste 1: Saque (Sucesso) ---");
        try{
            conta.sacar(200.0);
        } catch (SaldoInsuficienteException e){
            System.out.println("Falha (inesperada): " + e.getMessage());
        }
        System.out.println("Saldo atual: " + conta.getSaldo());
        System.out.println("---------------------------------");

        System.out.println("--- Teste 2: Saque (Saldo Insuficiente) ---");
        try{
            conta.sacar(1200.0);
        } catch (SaldoInsuficienteException e){
            System.out.println("Falha (inesperada): " + e.getMessage());
        }
        System.out.println("Saldo atual: " + conta.getSaldo());
        System.out.println("---------------------------------");

        System.out.println("--- Teste 3: Saque (Valor Inválido) ---");
        try{
            conta.sacar(-200.0);
        }  catch (SaldoInsuficienteException e){
            System.out.println("Falha (inesperada): " + e.getMessage());
        }
        System.out.println("Saldo atual: " + conta.getSaldo());
        System.out.println("---------------------------------");


    }
}


