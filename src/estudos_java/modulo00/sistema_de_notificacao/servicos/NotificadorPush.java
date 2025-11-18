package estudos_java.modulo00.sistema_de_notificacao.servicos;

public class NotificadorPush implements Notificador {
    @Override
    public void enviar(String mensagem) {
        System.out.println("[PUSH] Enviando: '" + mensagem + "'");
    }
}
