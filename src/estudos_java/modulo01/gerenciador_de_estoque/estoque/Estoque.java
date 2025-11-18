package estudos_java.modulo01.gerenciador_de_estoque.estoque;

import java.util.*;

public class Estoque {
    private Map<String, Integer> estoque;

    public Estoque() {
        this.estoque = new TreeMap<>();
    }

    public void adicionarRemessa(List<String> produtos) {
        for (String produto : produtos) {
            int contagemAtual = this.estoque.getOrDefault(produto, 0);
            this.estoque.put(produto, contagemAtual+1);
        }

    }

    public void imprimirProdutosEstoque(){
        System.out.println("Produtos no Estoque:");
        for (Map.Entry<String, Integer> entry : this.estoque.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
