package Desafio1;

public class Main {
	public static void main(String[] args) {

		Livro livro1 = new Livro("Harry Potter", "J.K. ROWLING", 5);

		Livro livro2 = new Livro("Diario de Pilar", "Flavia Lins e Silva", 3);

		Usuario usuario1 = new Usuario("Bruna da Silva", 230550);

		livro1.emprestarLivro(usuario1);

		livro2.emprestarLivro(usuario1);
		
		usuario1.exibirUsuario();

		livro1.exibirLivro();

		livro2.exibirLivro();

	}
}
