package OCP;

public class PagamentoDinheiro implements FormaPagamento {

    @Override
    public void processarPagamento(double valor) {
        System.out.println("O pagamento em dinheiro foi aprovado no valor de: " + valor);
    }
}