package estudos_java.modulo00.sistema_de_notificacao.servicos;

public class NotificadorEmail implements Notificador {

    @Override
    public void enviar(String mensagem){
        System.out.println("[E-MAIL] Enviando: '" + mensagem + "'");
    }
}
