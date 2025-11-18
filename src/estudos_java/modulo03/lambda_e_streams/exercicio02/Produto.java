package estudos_java.modulo03.lambda_e_streams.exercicio02;

class Produto {
    private String nome;
    private String categoria;
    private double preco;

    public Produto(String nome, String categoria, double preco) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
    }

    public String getCategoria() { return categoria; }
    public double getPreco() { return preco; }
    public String getNome() { return nome; }

    @Override
    public String toString() { return nome; }
}
