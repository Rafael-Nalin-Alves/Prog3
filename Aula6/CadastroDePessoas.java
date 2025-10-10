package Aula6;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CadastroDePessoas {

    public static void main(String[] args) {
        // Inicializa o Scanner e o HashMap para armazenar pares nome -> idade
        Scanner scanner = new Scanner(System.in);
        Map<String, Integer> pessoas = new HashMap<>();

        // 1. Cadastra pelo menos 5 pessoas usando o método put()
        pessoas.put("Ana", 25);
        pessoas.put("Carlos", 32);
        pessoas.put("Beatriz", 19);
        pessoas.put("Daniel", 45);
        pessoas.put("Fernanda", 28);

        System.out.println("Pessoas cadastradas inicialmente: " + pessoas);

        // 2. Pede um nome ao usuário e exibe a idade correspondente
        System.out.print("\nDigite um nome para buscar a idade: ");
        String nomeBusca = scanner.nextLine();

        if (pessoas.containsKey(nomeBusca)) {
            // Se o nome existe, usa get() para obter a idade
            Integer idade = pessoas.get(nomeBusca);
            System.out.println("A idade de " + nomeBusca + " é: " + idade + " anos.");
        } else {
            System.out.println("O nome '" + nomeBusca + "' não foi encontrado.");
        }

        // 3. Remove uma pessoa pelo nome
        System.out.print("\nDigite o nome da pessoa que deseja remover: ");
        String nomeRemover = scanner.nextLine();
        
        // Tenta remover a pessoa e verifica se a operação foi bem-sucedida
        Integer idadeRemovida = pessoas.remove(nomeRemover);

        if (idadeRemovida != null) {
            System.out.println(nomeRemover + " foi removido(a) com sucesso.");
        } else {
            System.out.println("Não foi possível remover, pois o nome '" + nomeRemover + "' não foi encontrado.");
        }

        // 4. Mostra o mapa atualizado
        System.out.println("\nMapa de pessoas atualizado: " + pessoas);

        scanner.close();
    }
}