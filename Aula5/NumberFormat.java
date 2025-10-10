package Aula5;

import java.util.Scanner;

public class NumberFormat {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Digite um número inteiro: ");
		String entrada = scanner.nextLine();
		try {
			int numero = Integer.parseInt(entrada);
			System.out.println("Você digitou o número: " + numero);
		} catch (NumberFormatException e) {
			System.out.println("Erro: Entrada inválida. Por favor, digite apenas números inteiros.");
		} finally {
			System.out.println("Encerrando programa...");
			scanner.close();
		}
	}
}
