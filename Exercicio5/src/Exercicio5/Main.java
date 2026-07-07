package Exercicio5;

public class Main {

	public static void main(String[] args) {
		
		Livro livro1 = new Livro("Harry Potter","J.K. Rowling", true);
		
		Livro livro2 = new Livro("Senhor dos Aneis","J.R.R. Tolkien", false);
		
		livro1.exibirInformacoes();
		
		livro2.exibirInformacoes();
		
		livro1.emprestar();
		
		livro2.emprestar();
		
		livro1.exibirInformacoes();
		
		livro2.exibirInformacoes();
		
		livro2.devolver();
	}
}
