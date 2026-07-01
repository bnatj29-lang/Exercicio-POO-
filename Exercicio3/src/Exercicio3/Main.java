package Exercicio3;

public class Main {

	public static void main(String[] args) {

		Aluno aluno = new Aluno();

		aluno.setNome("Bruna");
		aluno.setNota1(8.0);
		aluno.setNota2(6.0);

		System.out.println("Nome: " + aluno.getNome());
		System.out.println("Média: " + aluno.calcularMedia());
		System.out.println("Situação: " + aluno.verificarSituacao());

	}

}
