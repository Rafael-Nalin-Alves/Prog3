package Aula5;

import java.util.Scanner;

public class Arithmetic {
    private int numero1;
    private int numero2;

    public Arithmetic(int numero1, int numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    public int soma() {
        return numero1 + numero2;
    }

    public int subtracao() {
        return numero1 - numero2;
    }

    public int multiplicacao() {
        return numero1 * numero2;
    }

    public double divisao() {
        if (numero2 != 0) {
            return (double) numero1 / numero2;
        } else {
            throw new ArithmeticException("Divisão por zero não é permitida.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o primeiro número inteiro: ");
        int n1 = scanner.nextInt();
        System.out.print("Digite o segundo número inteiro: ");
        int n2 = scanner.nextInt();

        Arithmetic arit = new Arithmetic(n1, n2);
        try {
            double resultado = arit.divisao();
            System.out.println("Resultado da divisão: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        scanner.close();
    }
}
