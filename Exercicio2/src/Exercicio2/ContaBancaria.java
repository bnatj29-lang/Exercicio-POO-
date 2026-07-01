package Exercicio2;

public class ContaBancaria {
	private int numero;
	private String titular;
	private double saldo;
	
	public void criarConta(int numero,String titular, double saldo) {
		
		this.numero = numero;
		this.titular = titular;
		this.saldo = saldo;
		
	}
	
	public void depositar(double valor){
		
		this.saldo = this.saldo + valor;
		
	}
	
	public void sacar(double valor) {

	    if (this.saldo >= valor) {

	        this.saldo = this.saldo - valor;

	    } else {

	        System.out.println("Saldo insuficiente!");
	    }
	}
	
	public double consultarSaldo() {
		
		return this.saldo;
	}
	
	public void exibirDados() {
	    System.out.println("Número: " + this.numero);
	    System.out.println("Titular: " + this.titular);
	    System.out.println("Saldo: " + consultarSaldo());
	}	
}

