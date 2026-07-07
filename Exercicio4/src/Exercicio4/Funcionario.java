package Exercicio4;

public class Funcionario {

	private String nome;
	private double salario;
	private double salarioAntigo;
	
	public String getNome() {
		return nome;
		
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public double getSalario() {
		return salario;
	}
	
	public void setSalario(double salario) {
	 this.salario = salario;
}
	
	public void aumentarSalario(double percentual) {
		this.salarioAntigo = this.salario; 
		this.salario += this.salario * percentual / 100;
	}
	
	public double calcularSalarioAnual() {
		
		return this.salario * 12;
	}
	
	public void exibirDados() {
		System.out.println("Nome: " + getNome());
		System.out.println("Salário atual: " + getSalario());
		System.out.println("Salário anual: " + calcularSalarioAnual());
		System.out.println("Salário antigo: " + this.salarioAntigo);
	}
	
	
	
}