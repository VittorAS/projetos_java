package estudos_java.modulo02.armazem_de_generics.gerencia;

public class Caixa <T> {
    private T conteudo;

    public void guardar(T conteudo){
        this.conteudo = conteudo;
    }
    public T retirar(){
        return this.conteudo;
    }
}
