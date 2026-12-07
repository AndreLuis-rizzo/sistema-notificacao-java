public class SmsNotificacao implements Notificacao {
    @Override
    public boolean enviar(String destinatario, String mensagem) {
        if (destinatario == null || destinatario.isBlank()) {
            System.out.println("[ERRO SMS] Número inválido.");
            return false;
        }
        System.out.println("[SMS] Para: " + destinatario + " | Mensagem: " + mensagem);
        return true;
    }

    @Override
    public String getCanal() {
        return "SMS";
    }
}
