package OCP;

public class PagamentoPIX implements FormaPagamento {

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento via PIX foi aprovado no valor de " + valor);
    }
}
