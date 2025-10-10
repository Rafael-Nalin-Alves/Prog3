package Aula3;

public class exercicio1 {
	private String titulo;
	private String autor;

	// Construtor sem parâmetros (valores padrão)
	public exercicio1() {
		this.titulo = "Título Padrão";
		this.autor = "Autor Padrão";
	}

	// Construtor com parâmetros
	public exercicio1(String titulo, String autor) {
		this.titulo = titulo;
		this.autor = autor;
	}

	public void exibirDados() {
		System.out.println("Título: " + titulo);
		System.out.println("Autor: " + autor);
	}

	public static void main(String[] args) {
		exercicio1 livro1 = new exercicio1();
		exercicio1 livro2 = new exercicio1("O Senhor dos Anéis", "J.R.R. Tolkien");

		System.out.println("Livro 1:");
		livro1.exibirDados();
		System.out.println();
		System.out.println("Livro 2:");
		livro2.exibirDados();
	}
}
