package DIP;

public class Notificador {
    private Notificacoes notificacao;
    
    public Notificador(Notificacoes notificacao) {
        this.notificacao = notificacao;
    }
    
    public void AvisarNotificacaoAprovada(String mensagem) {
        notificacao.enviarNotificacao(mensagem);
    }
    public void AvisarNotificacaoReprovada(String mensagem) {
        notificacao.enviarNotificacao(mensagem);
    }
    public void AvisarNotificacaoPendente(String mensagem) {
        notificacao.enviarNotificacao(mensagem);
    }
}
