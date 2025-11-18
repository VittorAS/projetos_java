package estudos_java.modulo00.sistema_de_notificacao.servicos;

public class ServicoDeUsuario {

    private Notificador notificador;

    public ServicoDeUsuario(Notificador notificador) {
        this.notificador = notificador;
    }

    public void cadastrarUsuario(String nome){
        System.out.println("Usuário '" + nome + "' cadastrado");
        this.notificador.enviar("Bem-vindo ao sistema, " + nome + "!");
    }

}
