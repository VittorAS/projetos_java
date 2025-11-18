package estudos_java.modulo02.armazem_de_generics;

import estudos_java.modulo02.armazem_de_generics.gerencia.Caixa;

public class Main {
    public static void main(String[] args) {
        Caixa<String> caixaDeTexto = new Caixa<>();

        caixaDeTexto.guardar("Olá");
        caixaDeTexto.retirar();

        Caixa<Integer> caixaDeTexto2 = new Caixa<>();

        caixaDeTexto2.guardar(123);
        caixaDeTexto2.retirar();

        // caixaDeTexto.guardar(123);
    }
}

