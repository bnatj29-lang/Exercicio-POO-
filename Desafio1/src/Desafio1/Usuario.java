package Desafio1;

public class Usuario {
	
	public Usuario(String nome, float matricula) {
		super();
		this.nome = nome;
		this.matricula = matricula;
	}
	
	private String nome;
	private float matricula;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public float getMatricula() {
		return matricula;
	}
	public void setMatricula(float matricula) {
		this.matricula = matricula;
	}
	
	public void exibirUsuario() {
		System.out.println("Nome do usuario: " + this.nome);
		System.out.println("Matricula: " + this.matricula);
		System.out.println();
	}
}
