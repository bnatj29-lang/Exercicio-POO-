package Exercicio6;

public class Carro {
	
	private String modelo;
	private String marca;
	private double velocidadeAtual;
	
	public Carro (String modelo,String marca,double velocidadeAtual) {
		
		this.modelo = modelo;
		this.marca = marca;
		this.velocidadeAtual = velocidadeAtual;
	}
	
	public String getModelo(){
		return modelo;
	}
	
	public String getMarca() {
		return marca;
	}
	
	public double getVelocidadeAtual() {
		return velocidadeAtual;
	}
	
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	
	public void setMarca(String marca) {
		this.marca = marca;
	}
	
	public void setVelocidadeAtual(double velocidadeAtual) {
		this.velocidadeAtual = velocidadeAtual;
	}
	
	public void acelerar(int velocidadeAdicionar) {
		
		this.velocidadeAtual += velocidadeAdicionar;
	}
	
	public void frear(int velocidadeDiminuir) {
		
		velocidadeAtual -= velocidadeDiminuir;
		
		if(this.velocidadeAtual <= 0) {
			this.velocidadeAtual = 0;
			System.out.println("O carro está parado!");
		}
	}
	
	public void exibirVelocidade(){
		System.out.println("A velocidade do " + this.modelo + " é de " + this.velocidadeAtual + "km/h.");
		
	}
}
