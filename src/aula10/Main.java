package aula10;

public class Main {

	public static void main(String[] args) {
		Estoque estoque = new Estoque();
		
		estoque.setProduto("TV 50 Polegadas");
		estoque.getProduto();
		estoque.setProduto(" ");
		
		estoque.setPreco(-8);
		estoque.setPreco(80);
		estoque.getPreco();
		
		
		estoque.setAdicionarQuantidade(100);
		estoque.setVenda(0);
		
		estoque.getQuantidade();
		
		/*estoque.produto = "TV 50 Polegadas";
		estoque.quantidade = 12;
		estoque.preco = 1900;
		
		estoque.produto = "";
		estoque.quantidade = -50;
		estoque.preco = 0;
		*/
		
		estoque.visualizarProduto();
	}

}
