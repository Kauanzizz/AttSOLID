package SRP;

public class PedidoRelatorio {
    public void gerarRelatorio(Pedido pedido) {
        System.out.println("ID do pedido: " + pedido.getId());
        System.out.println("Cliente que fez o pedido: " + pedido.getCliente());
        System.out.println("Valor do pedido: R$" + pedido.getValorTotal());
        
        
    }
}
