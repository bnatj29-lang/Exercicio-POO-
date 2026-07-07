package Exercicio7;

public class Lampada {

	private boolean estadoLampada;
	
	public boolean isLigado() {
		return this.estadoLampada;
	}
	
	public void setEstadoLampada (boolean ligado) {
		this.estadoLampada = ligado;
	}
	
	public void ligar(){
		this.estadoLampada = true;
	
	}
	
	public void desligar(){
		this.estadoLampada = false;
		
	}
	
	public void mostrarEstado() {
		String statusLampada;
		
		if(this.estadoLampada) {
			statusLampada = "Ligada!";
		}else {
			statusLampada = "Desligada!";
		}
		
		System.out.println("A lampada esta: " + statusLampada);	
	}
}
