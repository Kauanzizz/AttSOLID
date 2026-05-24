package DIP;

public class EnvioWhatsApp implements Notificacoes {
    
    @Override 
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando Notificação via WhatsApp: " + mensagem);
    }   
}
