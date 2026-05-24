package ISP;

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente();
        Atendente atendente = new Atendente();
        Entregador entregador = new Entregador();

        gerente.gerenciarPedidos();
        gerente.gerenciarEntregas();
        gerente.gerarRelatorio();
        gerente.enviarNotificacao("Seu pedido foi entregue com sucesso!");

        atendente.gerenciarPedidos();
        entregador.gerenciarEntregas();
    }
}
