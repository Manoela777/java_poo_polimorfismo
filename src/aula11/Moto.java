package aula11;

public class Moto extends Veículo{
	@Override
	public void calcularPreco(int qtdHoras) {
		// TODO Auto-generated method stub
			int calc = qtdHoras * 10;
			System.out.println("O valor a pagar é: R$" + calc);
	}
}
