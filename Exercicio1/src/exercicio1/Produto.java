package exercicio1;

public class Produto {

	// ATRIBUTOS
	// São as características/variaveis do objeto Produto

	private String nome;
	private double preco;
	private int quantidade;

	// MÉTODOS
	// São as ações que o objeto pode executar

	public void cadastrar(
			String nomeInformado,
			double precoInformado,
			int quantidadeInicial) {

		// this. representa o atributo que pertence ao objeto

		this.nome = nomeInformado;
		this.preco = precoInformado;
		this.quantidade = quantidadeInicial;
	}

	public void aumentarEstoque(int quantidadeAdicionar) {

		// quantidade atual do produto
		// +
		// quantidade que o usuário informou

		this.quantidade =
				this.quantidade + quantidadeAdicionar;
	}

	public void diminuirEstoque(int quantidadeRetirar) {

		// quantidade atual do produto
		// -
		// quantidade que o usuário informou

		this.quantidade =
				this.quantidade - quantidadeRetirar;
	}

	// Como irei usar retur nao pode ser avoid, avoid é somente para quando nao houver retorno de valor
	public double calcularValorTotal() {
		 // devolve o valor total do estoque
				return this.preco * this.quantidade;
	}

	public void exibirDados() {
		System.out.println("Nome: " + this.nome);
		System.out.println("Preço: " + this.preco);
		System.out.println("Quantidade: " + this.quantidade);
		System.out.println("Valor total: " + calcularValorTotal());

	}
}