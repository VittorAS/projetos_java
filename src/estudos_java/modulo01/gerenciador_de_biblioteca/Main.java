package estudos_java.modulo01.gerenciador_de_biblioteca;

import estudos_java.modulo01.gerenciador_de_biblioteca.gerenciador.Biblioteca;
import estudos_java.modulo01.gerenciador_de_biblioteca.gerenciador.Livro;

public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.adicionarLivro(new Livro("O Senhor dos Anéis", "J.R.R. Tolkien"));
        biblioteca.adicionarLivro(new Livro("O Hobbit", "J.R.R. Tolkien"));
        biblioteca.adicionarLivro(new Livro("O Código Da Vinci", "Dan Brown"));
        biblioteca.adicionarLivro(new Livro("Anjos e Demônios", "Dan Brown"));
        biblioteca.adicionarLivro(new Livro("O Silmarillion", "J.R.R. Tolkien"));

        biblioteca.imprimirCatalogo();
    }
}


