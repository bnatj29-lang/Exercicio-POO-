package Exercicio8;

public class Retangulo {
	
	private double largura;
	private double altura;
	
	public double getLargura() {
		return this.largura;
	}
	
	public double getAltura() {
		return this.altura;
	}
	
	public void setLargura(double largura) {
		this.largura = largura;
	}
	
	public void setAltura(double altura) {
		this.altura = altura;
	}
	
	public double calcularArea() {
		
		return this.altura * this.largura;
		
	}
	
	public double calcularPerimetro() {
		
		return 2 * (this.largura + this.altura);
	}
	
	public void exibirInformacoes() {
		System.out.println("A area do retangulo é: " + this.calcularArea());
		System.out.println("O perimetro do retangulo é: " + this.calcularPerimetro());
	}

}
