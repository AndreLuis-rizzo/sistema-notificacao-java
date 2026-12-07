public interface Notificacao {
    boolean enviar(String destinatario, String mensagem);
    String getCanal();
}
