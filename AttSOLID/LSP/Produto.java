package LSP;

public class Produto {
    int id;
    String nomeProduto;
    double preco;

    public Produto(int id, String nomeProduto, double preco) {
        this.id = id;
        this.nomeProduto = nomeProduto;
        this.preco = preco;
    }

    public int getId() {
        return id;
    }
    
    public String getNomeProduto() {
        return nomeProduto;
    }

    public double getPreco() {
        return preco;
    }
    public void exibirDetalhes() {
        System.out.println("ID: " + id);
        System.out.println("Nome do Produto: " + nomeProduto);
        System.out.println("Preço: R$" + preco);
    }
}
