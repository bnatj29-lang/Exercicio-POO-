package Exercicio10;

public class Main {

	public static void main(String[] args) {
		
		Celular celular = new Celular();
		
		celular.carregar(100);
		
		celular.usar(99);
		
		celular.mostrarBateria();
		
		celular.usar(10);

		celular.mostrarBateria();
		
		celular.carregar(110);
		
		celular.mostrarBateria();
	}

}
