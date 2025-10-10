package Aula5;

public class Raiz {

    public static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            throw new IllegalArgumentException("Número negativo não possui raiz quadrada real.");
        }
        return Math.sqrt(numero);
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        try {
            System.out.print("Digite um número inteiro para calcular a raiz quadrada: ");
            int numero = scanner.nextInt();
            double resultado = calcularRaiz(numero);
            System.out.println("A raiz quadrada de " + numero + " é " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}