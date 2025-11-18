package estudos_java.modulo01.gerenciador_de_biblioteca.gerenciador;

public class Livro {
    private String titulo;
    private String autor;

    public Livro(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getAutor() {
        return this.autor;
    }

    @Override
    public String toString() {
        return "Livro{" + "titulo='" + titulo + '\'' + '}';
    }

}
