package Aula3;

class Pessoa {
	private String nome;
	private int idade;

	public Pessoa(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}
}

class Aluno extends Pessoa {
	private String matricula;

	public Aluno(String nome, int idade, String matricula) {
		super(nome, idade);
		this.matricula = matricula;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public void exibirInformacoes() {
		System.out.println("Nome: " + getNome());
		System.out.println("Idade: " + getIdade());
		System.out.println("Matrícula: " + getMatricula());
	}
}

public class exercicio2 {
	public static void main(String[] args) {
		Aluno aluno = new Aluno("Maria", 20, "20251234");
		aluno.exibirInformacoes();

		// Testando métodos get e set
		aluno.setNome("João");
		aluno.setIdade(22);
		aluno.setMatricula("20259999");

		System.out.println("\nApós modificações:");
		System.out.println("Nome: " + aluno.getNome());
		System.out.println("Idade: " + aluno.getIdade());
		System.out.println("Matrícula: " + aluno.getMatricula());
	}
}
