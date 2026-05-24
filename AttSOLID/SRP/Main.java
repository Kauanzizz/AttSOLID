package SRP;

public class Main {
    public static void main(String[] args) {
        PedidoRepository pedidoRepository = new PedidoRepository();
        PedidoRelatorio pedidoRelatorio = new PedidoRelatorio();

        Pedido pedido = new Pedido(01, "Kauan", 82.00);
        pedidoRepository.salvar(pedido);
        pedidoRelatorio.gerarRelatorio(pedido);

        
    }
}
