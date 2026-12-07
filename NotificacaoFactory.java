public abstract class NotificacaoFactory {
    // Factory Method
    public abstract Notificacao criarNotificacao();

    public void despachar(String destinatario, String mensagem) {
        Notificacao canal = criarNotificacao();
        boolean enviado = canal.enviar(destinatario, mensagem);
        System.out.println("Canal: " + canal.getCanal() + " | Status: " + (enviado ? "ENVIADO" : "FALHA"));
    }
}

class EmailNotificacaoFactory extends NotificacaoFactory {
    @Override
    public Notificacao criarNotificacao() {
        return new EmailNotificacao();
    }
}

class SmsNotificacaoFactory extends NotificacaoFactory {
    @Override
    public Notificacao criarNotificacao() {
        return new SmsNotificacao();
    }
}

class PushNotificacaoFactory extends NotificacaoFactory {
    @Override
    public Notificacao criarNotificacao() {
        return new PushNotificacao();
    }
}