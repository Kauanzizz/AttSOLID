package SRP;

public class PedidoRepository {
    public void salvar(Pedido pedido) {
        System.out.println("O pedido: #" + pedido.getId() + " do cliente " + pedido.getCliente() + " foi salvo com sucesso! Valor total: R$" + pedido.getValorTotal());
    }
}
