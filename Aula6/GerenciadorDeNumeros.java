package Aula6;

import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorDeNumeros {

    public static void main(String[] args) {
        // Inicializa o Scanner para ler a entrada do usuário e o ArrayList para armazenar os números
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        // 1. Pede ao usuário para inserir 10 números inteiros
        System.out.println("Por favor, insira 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int numero = scanner.nextInt();
            numeros.add(numero); // Adiciona o número à lista
        }

        // 2. Exibe todos os números inseridos
        System.out.println("\nNúmeros inseridos: " + numeros);

        // 3. Calcula a soma e a média
        int soma = 0;
        for (Integer numero : numeros) {
            soma += numero;
        }
        double media = (double) soma / numeros.size();

        // Mostra a soma e a média
        System.out.println("Soma total dos números: " + soma);
        System.out.println("Média dos números: " + media);

        // 4. Remove os números pares da lista
        // O método removeIf() usa uma expressão lambda para remover elementos que satisfazem a condição
        numeros.removeIf(numero -> numero % 2 == 0);

        // 5. Exibe a lista atualizada sem os números pares
        System.out.println("\nLista após remover os números pares: " + numeros);

        // Fecha o scanner para evitar vazamento de recursos
        scanner.close();
    }
}
