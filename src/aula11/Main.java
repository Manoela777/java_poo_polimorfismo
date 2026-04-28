package aula11;

public class Main {

	public static void main(String[] args) {
		Carro carro = new Carro();
		
		carro.setPlaca("ABC0D12");
		carro.setCor("Preto");
		carro.setModelo("Creta");
		carro.setQtdPortas(4);
		carro.setHorarioEntrada("19:20");
		//ficou estacionado três horas
		carro.calcularPreco(3);
		
		Moto moto = new Moto();
		
		moto.setPlaca("EFG1H34");
		moto.setCor("Vermelho");
		moto.setModelo("Honda");
		moto.setHorarioEntrada("22:00");
		//ficou estacionado três horas
		moto.calcularPreco(3);
	}
	

}
