package Exercicio10;

public class Celular {
	private String modelo;
	private int bateria;
	
	public String getModelo() {
		return this.modelo;
	}
	
	public int getBateria() {
		return this.bateria;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	
	public void setBateria(int bateria) {
		this.bateria = bateria;
	}
	
	public void carregar(int bateria) {
		
		if(this.bateria + bateria > 100) {
			System.out.println("A bateria nao pode ultrapassar a 100%!");
		}else {
			this.bateria += bateria;
		}
	}

	public void usar(int percentual) {
		if(this.bateria - percentual < 0) {
			System.out.println("Bateria nao pode ficar abaixo de 0!");
		}else {
			this.bateria -= percentual;
		}
	}
	
	public void mostrarBateria() {

		System.out.println("A bateria está em: " + this.bateria + "%");
	}

}
