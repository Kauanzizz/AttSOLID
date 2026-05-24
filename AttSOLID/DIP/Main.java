package DIP;

public class Main {
    public static void main(String[] args) {
        Notificacoes notificacaoEmail = new EnvioEmail();
        Notificador notificadorEmail = new Notificador(notificacaoEmail);
        notificadorEmail.AvisarNotificacaoPendente("Sua solicitação está pendente, aguarde.");

        Notificacoes notificacaoSMS = new EnvioSMS();
        Notificador notificadorSMS = new Notificador(notificacaoSMS);
        notificadorSMS.AvisarNotificacaoAprovada("Sua solicitação foi aprovada.");

        Notificacoes notificacaoWhatsapp = new EnvioWhatsApp();
        Notificador notificadorwhatsapp = new Notificador (notificacaoWhatsapp);
        notificadorwhatsapp.AvisarNotificacaoReprovada("Sua solicitação foi reprovada");
    }
}
