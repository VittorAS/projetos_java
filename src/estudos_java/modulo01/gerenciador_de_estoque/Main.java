package estudos_java.modulo01.gerenciador_de_estoque;

import estudos_java.modulo01.gerenciador_de_estoque.estoque.Estoque;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> remessa1 = Arrays.asList(
                "Maçã", "Laranja", "Maçã", "Banana",
                "Laranja", "Maçã", "Pera", "Banana"
        );
        List<String> remessa2 = Arrays.asList(
                "Maçã", "Banana",
                "Laranja", "Maçã", "Pera", "Banana"
        );

        Estoque meuEstoque = new Estoque();

        meuEstoque.adicionarRemessa(remessa1);
        meuEstoque.adicionarRemessa(remessa2);

        meuEstoque.imprimirProdutosEstoque();

    }
}



