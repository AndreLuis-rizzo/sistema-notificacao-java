public class Main {
    public static void main(String[] args) {
        NotificacaoFactory emailFactory = new EmailNotificacaoFactory();
        NotificacaoFactory smsFactory = new SmsNotificacaoFactory();
        NotificacaoFactory pushFactory = new PushNotificacaoFactory();

        emailFactory.despachar("usuario@dominio.com", "Bem-vindo ao sistema!");
        smsFactory.despachar("+5588999990000", "Seu código de verificação é 4921.");
        pushFactory.despachar("device_token_abc123", "Você recebeu uma nova atualização.");
    }
}