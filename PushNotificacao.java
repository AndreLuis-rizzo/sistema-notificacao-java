
public class PushNotificacao implements Notificacao {
    @Override
    public boolean enviar(String destinatario, String mensagem) {
        if (destinatario == null || destinatario.isBlank()) {
            System.out.println("[ERRO PUSH] Token ausente.");
            return false;
        }
        System.out.println("[PUSH] Token: " + destinatario + " | Mensagem: " + mensagem);
        return true;
    }

    @Override
    public String getCanal() {
        return "PUSH";
    }
}
