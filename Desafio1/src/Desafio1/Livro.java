package Desafio1;

public class Livro {

	public Livro(String titulo, String autor, int quantidadeDisponivel) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.quantidadeDisponivel = quantidadeDisponivel;
	}

	private String titulo;
	private String autor;
	private int quantidadeDisponivel;
	private Usuario usuario;

	public int getQuantidadeDisponivel() {
		return quantidadeDisponivel;
	}

	public void setQuantidadeDisponivel(int quantidadeDisponivel) {
		this.quantidadeDisponivel = quantidadeDisponivel;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public void emprestarLivro(Usuario usuario) {
		if (this.quantidadeDisponivel > 0) {
			this.usuario = usuario;
			this.quantidadeDisponivel -= 1;

		} else {
			System.out.println("Sem estoque!");
		}
	}

	public void devolverLivro() {
		this.usuario = null;
		quantidadeDisponivel += 1;

	}

	public void exibirLivro() {
		System.out.println("Titulo: "+ this.titulo);
		System.out.println("Autor: " + this.autor);
		System.out.println("Estoque disponivel: " + this.quantidadeDisponivel);
		System.out.println();
		
		if (this.usuario != null) {
		System.out.print("Livro emprestado para: ");
		this.usuario.exibirUsuario();
		}else {
			System.out.println("Estoque completo!");
		}
	}

}

	
