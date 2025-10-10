import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class LeitorDeArquivo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o nome do arquivo de texto: ");
        String nomeDoArquivo = scanner.nextLine();

        try (
            FileInputStream fis = new FileInputStream(nomeDoArquivo); // Abre um fluxo de bytes do arquivo.
            InputStreamReader isr = new InputStreamReader(fis); // Converte os bytes em caracteres.
            BufferedReader br = new BufferedReader(isr) // Lê os caracteres em buffer para eficiência.
        ) {
            String linha;
            System.out.println("\n--- Conteúdo do Arquivo ---");
            while ((linha = br.readLine()) != null) {
                System.out.println(linha); // Exiba o conteúdo completo no console.
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}