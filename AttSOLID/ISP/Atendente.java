package ISP;

public class Atendente implements GerenciadorPedidos, EnviarNotificacao {
    @Override 
    public void gerenciarPedidos() {
        // Lógica para gerenciar pedidos
        System.out.println("Gerenciando pedidos...");
    }

    @Override 
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando notificação: " + mensagem);
    }
}
