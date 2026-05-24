package ISP;

public class Gerente implements GerenciadorPedidos, GerenciadorEntregas, GerarRelatorio, EnviarNotificacao {
    
    @Override
    public void gerenciarPedidos() {
        System.out.println("Gerenciando pedidos...");
    }

    @Override
    public void gerenciarEntregas() {
        System.out.println("Gerenciando entregas...");
    }

    @Override 
    public void gerarRelatorio() {
        System.out.println("Gerando relatório...");
    }

    @Override 
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando notificação: " + mensagem);
    }
    
}
