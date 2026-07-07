
public class Veiculo {
	
	private String placa;
	private String modelo;
	private int ano;
	private boolean disponivel;
	
	public Veiculo(String placa, String modelo, int ano) {
		super();
		this.placa = placa;
		this.modelo = modelo;
		this.ano = ano;
		this.disponivel = true;
	}
	public String getPlaca() {
		return placa;
	}
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public int getAno() {
		return ano;
	}
	public void setAno(int ano) {
		this.ano = ano;
	}
	public boolean isDisponivel() {
		return disponivel;
	}
	public void setDisponivel(boolean disponivel) {
		this.disponivel = disponivel;
	}
	
	public void alugarVeiculo() {
		if (this.disponivel) {
			this.disponivel = false;
			System.out.println("Carro alugado com sucesso!");
			System.out.println();
		}else {
			System.out.println("Carro indisponivel!");
			System.out.println();
		}
			
	}
	
	public void devolverVeiculo() {
		
		if (!this.disponivel) {
		this.disponivel = true;
		System.out.println("Carro devolvido com suesso!");
		System.out.println();
		}else {
			System.out.println("Carro ainda nao foi alugado!");
			System.out.println();
		}
		
	}
	
	public void informacoesVeiculos() {
		System.out.println("Nome: " + this.modelo);
		System.out.println("Placa: " + this.placa);
		System.out.println("Ano: " + this.ano);
		System.out.println();
	}
}
