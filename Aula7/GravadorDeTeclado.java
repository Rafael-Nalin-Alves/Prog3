import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Scanner;

public class GravadorDeTeclado {

    public static void main(String[] args) {
        try (
            Scanner scanner = new Scanner(System.in);
            
            PrintStream ps = new PrintStream("saida.txt")
        ) {
            System.out.println("Digite as linhas de texto. Digite 'FIM' para encerrar.");

            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();

                if (linha.equalsIgnoreCase("FIM")) {
                    break; // Encerra o loop sem gravar a palavra "FIM".
                }
                
                ps.println(linha);
            }
            System.out.println("Dados gravados com sucesso em saida.txt.");

        } catch (FileNotFoundException e) {
            System.err.println("Erro ao criar o arquivo de saída: " + e.getMessage());
        }
    }
}