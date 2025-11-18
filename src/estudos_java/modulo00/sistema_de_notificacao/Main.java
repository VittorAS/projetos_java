package estudos_java.modulo00.sistema_de_notificacao;

import estudos_java.modulo00.sistema_de_notificacao.servicos.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Cenário 1: Notificando por Email ---");

        Notificador notificacaoEmail = new NotificadorEmail();
        ServicoDeUsuario servicoEmail = new ServicoDeUsuario(notificacaoEmail);

        servicoEmail.cadastrarUsuario("Anna");

        System.out.println("--- Cenário 2: Notificando por SMS ---");

        Notificador notificacaoSMS = new NotificadorSMS();
        ServicoDeUsuario servicoSMS = new ServicoDeUsuario(notificacaoSMS);

        servicoSMS.cadastrarUsuario("Pedro");

        System.out.println("--- Cenário 3: Notificando por PUSH ---");

        Notificador notificacaoPush = new NotificadorPush();
        ServicoDeUsuario servicoPush = new ServicoDeUsuario(notificacaoPush);

        servicoPush.cadastrarUsuario("Sidney");


    }
}
