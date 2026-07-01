package Exercicio3;

public class Aluno {

	private String nome;
	private double nota1;
	private double nota2;
	
	public String getNome() {
		return this.nome;
	}
	
	public double getnota1() {
		return this.nota1;
	}
	
	public double getnota2() {
		return this.nota2;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void setNota1(double nota1) {
		this.nota1 = nota1;
	}
	
	public void setNota2(double nota2) {
		this.nota2 = nota2;
	}
	
	 public double calcularMedia() {
	        return (this.nota1 + this.nota2) / 2;
	    }
	
	 public String verificarSituacao() {

	        double media = calcularMedia();

	        if (media >= 7) {
	            return "Aprovado";
	        } else if (media >= 5 && media < 7) {
	            return "Recuperação";
	        } else {
	            return "Reprovado";
	        }
	    }
	}