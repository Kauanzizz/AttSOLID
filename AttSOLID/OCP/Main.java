package OCP;

public class Main {
   public static void main(String[] args) {
     FormaPagamento pagamentoDinheiro = new PagamentoDinheiro();
    FormaPagamento pagamentoCartao = new PagamentoCartao();
    FormaPagamento pagamentoPIX = new PagamentoPIX();

    pagamentoDinheiro.processarPagamento(100.0);
    pagamentoCartao.processarPagamento(200.0);
    pagamentoPIX.processarPagamento(300.0);
  } 
}
