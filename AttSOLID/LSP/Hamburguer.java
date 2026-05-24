package LSP;

public class Hamburguer extends Produto { 
    private String tipoPao;
    private String tipoCarne;

    public Hamburguer( int id, String tipoPao, String tipoCarne, String nomeProduto, double preco) {
        super(id, nomeProduto, preco);
        this.tipoPao = tipoPao;
        this.tipoCarne = tipoCarne;
    }

    public void exibirDetalhes() {
        System.out.println("ID: " + getId());
        System.out.println("Nome do Hamburguer: " + getNomeProduto());
        System.out.println("Tipo de Pão: " + tipoPao);
        System.out.println("Tipo de Carne: " + tipoCarne);
        System.out.println("Preço: R$" + getPreco());
    }

}
