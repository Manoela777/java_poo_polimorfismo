package aula10;

public class Estoque {
	private String produto;
	private double preco;
	private int quantidade;
	
	public String getProduto() {
		return produto;
	}
	
	public void setProduto(String nome) {
		if (nome != null && !nome.trim().isEmpty()) {
			this.produto = nome;
		} else {
			System.out.println("Nome válido!");
		}
		
	}
	
	public double getPreco() {
		return preco;
	}
	
	public void setPreco(double preço){
		if (preço < 0) {
			System.out.println("Preço inválido!");
			
		} else {
			this.preco = preço;
			System.out.println("Preço válido!");
		}
	}
	
	public int getQuantidade() {
		return quantidade;
	}
	
	public void setVenda(double item) {
		if (item < 0 || item > quantidade || item == 0) {
			System.out.println("Venda não pode ser realizada!");
		} else {
			this.quantidade -= item;
		}
	}
	
	public void setAdicionarQuantidade(double qtd) {
		if (qtd > 0) {
			this.quantidade += qtd;
		} else {
			System.out.println("Quantidade não pode ser negativa!");
		}
	}
	
	public void visualizarProduto() {
		System.out.println("Nome: " + produto);
		System.out.println("Preço: " + preco);
		System.out.println("Quantidade: " + quantidade);
	}
}
