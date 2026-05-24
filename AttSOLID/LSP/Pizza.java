package LSP;

public class Pizza extends Produto {
    private String sabor; 
    
    public Pizza( int id, String sabor, String nomeProduto, double preco) {
        super(id, nomeProduto, preco);
        this.sabor = sabor;
    }
    
    public void exibirDetalhes() {
        System.out.println("ID: " + getId());
        System.out.println("Nome do Pizza: " + getNomeProduto());
        System.out.println("Preço: R$" + getPreco());
        System.out.println("Sabor: " + sabor); 
    }
    
}
