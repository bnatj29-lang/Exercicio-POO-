package Exercicio4;

public class Main {

	public static void main(String[] args) {
		
		Funcionario funcionario = new Funcionario ();
		Funcionario funcionario1 = new Funcionario ();
		Funcionario funcionario2 = new Funcionario ();
		Funcionario funcionario3 = new Funcionario ();
		
			
			funcionario.setNome("Bruna");
			funcionario.setSalario(1000);
			
			double salarioAntigo = funcionario.getSalario();
			
			funcionario.aumentarSalario(15);
			
			
			funcionario.exibirDados();
			
		}

	}


