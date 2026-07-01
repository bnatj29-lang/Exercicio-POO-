package Exercicio2;

public class Main {

	public static void main(String[] args) {
		
		ContaBancaria conta = new ContaBancaria();
		
		conta.criarConta(5656,"Bruna",500);

		conta.depositar(1000);
		
		conta.sacar(300);
		
		conta.sacar(900);
		
		conta.exibirDados();
	}
}
