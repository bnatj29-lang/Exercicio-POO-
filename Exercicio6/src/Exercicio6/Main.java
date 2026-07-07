package Exercicio6;

public class Main {

	public static void main(String[] args) {
		
		Carro carro1 = new Carro("Kicks","Nissan", 50);
		Carro carro2 = new Carro("Duster","Renault", 70);
		
		
		carro1.acelerar(20);
		carro2.acelerar(10);
		carro1.frear(5);
		carro2.frear(30);
		carro1.exibirVelocidade();
		carro2.exibirVelocidade();
		carro1.frear(70);
		carro1.exibirVelocidade();
		
	}

}
