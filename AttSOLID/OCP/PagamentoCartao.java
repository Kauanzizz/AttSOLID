package OCP;

public class PagamentoCartao implements FormaPagamento {
    
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento do cartão foi aprovado no valor de: " + valor);
    }
}
