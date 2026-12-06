package entities;

public class Alunos {
	private int matricula;
	private String nome;
	private double nota;

	public Alunos(int matricula, String nome, double nota) {
		this.matricula = matricula;
		this.nome = nome;
		this.nota = nota;
	}

	public int getMatricula() {
		return matricula;
	}

	public void adicionarPontos(double pontos) {
		nota += pontos;
		if (nota > 10.0) {
			nota = 10.0;
		}
	}

	
	@Override
	public String toString() {
		return matricula + ", " + nome + ", " + String.format("%.2f", nota);
	}
 }