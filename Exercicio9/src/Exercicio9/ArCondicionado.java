package Exercicio9;

public class ArCondicionado {
	private int temperaturaAtual;

	public int getTemperaturaAtual() {
		return this.temperaturaAtual;
	}

	public void setTemperaturaAtual(int temperaturaAtual) {
		this.temperaturaAtual = temperaturaAtual;
	}

	public void aumentarTemperatura(int graus) {
		if (this.temperaturaAtual + graus > 30) {
			System.out.println("Valor inválido, temperatura nao pode ser superior a 30 graus!");
		} else {
			this.temperaturaAtual += graus;
		}
	}

	public void diminuirTemperatura(int graus) {
		if (this.temperaturaAtual - graus < 16) {
			System.out.println("Valor inválido! Temperatura nao pode ser abaixo de 16 graus");
		} else {
			this.temperaturaAtual -= graus;
		}
	}

	public void exibirTemperatura() {
		System.out.println("Temperatura atual: " + this.temperaturaAtual + "°C");
	}
}
