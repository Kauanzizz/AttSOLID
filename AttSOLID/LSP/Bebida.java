package LSP;

public class Bebida extends Produto { 
    private double QtdLitros;

    
    public Bebida(int id ,double QtdLitros, String nomeProduto, double preco){
        super(id, nomeProduto, preco);
        this.QtdLitros = QtdLitros;
    }

    public void exibirDetalhes() {
        System.out.println("ID: " + getId());
        System.out.println("Nome da Bebida: " + getNomeProduto());
        System.out.println("Quantidade em Litros: " + QtdLitros);
        System.out.println("Preço: R$" + getPreco());
    }
}
