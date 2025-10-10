package Aula6;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ColetorDePalavrasUnicas {

    public static void main(String[] args) {
        // Inicializa o Scanner e o HashSet para armazenar palavras únicas
        Scanner scanner = new Scanner(System.in);
        Set<String> palavrasUnicas = new HashSet<>();

        System.out.println("Digite várias palavras. Digite 'fim' para parar.");
        String palavra;

        // 1. Loop para ler palavras até que o usuário digite "fim"
        while (true) {
            System.out.print("> ");
            palavra = scanner.nextLine();

            if (palavra.trim().equalsIgnoreCase("fim")) {
                break; // Encerra o loop
            }
            palavrasUnicas.add(palavra); // Adiciona a palavra ao conjunto (duplicadas são ignoradas)
        }

        // 2. Exibe todas as palavras únicas digitadas
        System.out.println("\nPalavras únicas digitadas:");
        for (String p : palavrasUnicas) {
            System.out.println("- " + p);
        }

        // 3. Verifica se a palavra "Java" foi digitada
        if (palavrasUnicas.contains("Java")) {
            System.out.println("\nA palavra 'Java' foi digitada!");
        } else {
            System.out.println("\nA palavra 'Java' não foi encontrada na lista.");
        }

        scanner.close();
    }
}
