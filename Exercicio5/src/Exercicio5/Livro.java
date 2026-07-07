package Exercicio5;

public class Livro {

	private String titulo;
	private String autor;
	private boolean disponivel;

	public Livro(String titulo, String autor, boolean disponivel) {

		this.titulo = titulo;
		this.autor = autor;
		this.disponivel = disponivel;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	public boolean isDisponivel() {
		return disponivel;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public void setDisponivel(boolean disponivel) {
		this.disponivel = disponivel;
	}

	public void emprestar() {

		if (this.disponivel) {

			this.disponivel = false;
			System.out.println("---- Situacao ----");
			System.out.println("O livro " + this.titulo + " foi emprestado!");
			System.out.println();
		} else {
			System.out.println("---- Situacao ----");
			System.out.println("O livro " + this.titulo + " está indisponivel!");
			System.out.println();
		}
	}

	public void devolver() {

		this.disponivel = true;
		
		System.out.println("---- Situacao ----");
		System.out.println("O Livro " + this.titulo + " foi devolvido!");
		System.out.println();
	}

	public void exibirInformacoes() {
		
		String textoDisponivel;
		
		if(this.disponivel) {
			textoDisponivel = "Sim";
		}else {
			textoDisponivel = "Nao";
		}
		
	    System.out.println("----- LIVRO -----");
	    System.out.println("Titulo: " + getTitulo());
	    System.out.println("Autor: " + getAutor());
	    System.out.println("Esta disponivel? " + textoDisponivel);
	    System.out.println("-----------------");
	    System.out.println();
	}

}
