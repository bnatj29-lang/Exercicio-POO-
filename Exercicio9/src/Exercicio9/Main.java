package Exercicio9;

public class Main {
	public static void main(String[] args) {
		
		ArCondicionado ar = new ArCondicionado();
		
		ar.aumentarTemperatura(30);
		
		ar.diminuirTemperatura(1);
		
		ar.exibirTemperatura();
		
		ar.aumentarTemperatura(2);
		
		ar.exibirTemperatura();
		
		ar.diminuirTemperatura(32);
		
		ar.exibirTemperatura();
	}
}
