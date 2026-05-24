package LSP;
import java.util.ArrayList;
import java.util.List;

public class Main {
 public static void main(String[] args) {

    List<Produto> produtos = new ArrayList<>();
    produtos.add(new Hamburguer(1, "Pão de Brioche", "Carne boa", "Hamburguer Gourmet", 29.90));
    produtos.add(new Pizza(2, "Calabresa", "Pizza de Calabresa", 39.90));
    produtos.add(new Bebida(1, 1.5, "Coca-Cola", 7.50));

    for (Produto produto : produtos) {
       produto.exibirDetalhes();

    }
    }
}
