public class EmailNotificacao implements Notificacao {
    @Override
    public boolean enviar(String destinatario, String mensagem) {
        if (destinatario == null || !destinatario.contains("@")) {
            System.out.println("[ERRO E-MAIL] Destinatário inválido.");
            return false;
        }
        System.out.println("[E-MAIL] Para: " + destinatario + " | Mensagem: " + mensagem);
        return true;
    }

    @Override
    public String getCanal() {
        return "EMAIL";
    }
}

