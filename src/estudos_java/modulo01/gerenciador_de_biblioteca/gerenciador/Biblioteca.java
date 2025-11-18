package estudos_java.modulo01.gerenciador_de_biblioteca.gerenciador;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Biblioteca {
    private Map<String, List<Livro>> catalogo;

    public Biblioteca() {
        this.catalogo = new TreeMap<>();
    }

    public void adicionarLivro(Livro livro){
        String autor = livro.getAutor();

        if (catalogo.containsKey(autor)) {
            List<Livro> listaExistente = catalogo.get(autor);
            listaExistente.add(livro);
        } else {
            List<Livro> novaLista = new ArrayList<>();
            novaLista.add(livro);
            catalogo.put(autor, novaLista);
        }

        // catalogo.computeIfAbsent(autor, k -> new ArrayList<>()).add(livro);
        // Metodo ATUALIZADO

    }

    public void imprimirCatalogo(){
        System.out.println("--- Catálogo da Biblioteca ---");

        for(Map.Entry<String, List<Livro>> entry : catalogo.entrySet()){
            String autor = entry.getKey();
            List<Livro> livros = entry.getValue();

            System.out.println("Autor: " + autor);

            for (Livro livro : livros) {
                System.out.println(" -" + livro.getTitulo());
            }
        }
    }
}
