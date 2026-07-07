package exercicio1;

public class Main {

	public static void main(String[] args) {
		
		// 1 - Criar um objeto Produto
		
		Produto produto = new Produto ();

		//nome do objeto + nome do metodo()
		
		//2 - Cadastrar um produto
		
		produto.cadastrar("Arroz",10.50, 50);
		
		// 3 - Adicionar 20 unidades ao estoque
		
		produto.aumentarEstoque(20);
		
		// 4 - Retirar 5 unidades do estoque
		
		produto.diminuirEstoque(5);
		produto.aumentarEstoque(25);
		//quantidade = 70
		// 5 - Exibir todas as informações
		
		produto.calcularValorTotal();
		
	}

}
