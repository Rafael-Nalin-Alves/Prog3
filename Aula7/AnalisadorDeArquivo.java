import java.io.File;
import java.util.Scanner;

public class AnalisadorDeArquivo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o caminho de um arquivo ou diretório: ");
        String caminho = scanner.nextLine();

        File arquivoOuDiretorio = new File(caminho);

        if (arquivoOuDiretorio.exists()) {
            System.out.println("\n--- Análise do Recurso ---");
            
            System.out.println("Caminho Absoluto: " + arquivoOuDiretorio.getAbsolutePath());

            if (arquivoOuDiretorio.isDirectory()) {
                System.out.println("Tipo: É um diretório.");
                
                // Se for um diretório, liste os arquivos contidos nele. 
                System.out.println("Conteúdo do diretório:");
                File[] conteudo = arquivoOuDiretorio.listFiles();
                if (conteudo != null && conteudo.length > 0) {
                    for (File item : conteudo) {
                        System.out.println("  - " + item.getName() + (item.isDirectory() ? "/" : ""));
                    }
                } else {
                    System.out.println("  (O diretório está vazio)");
                }

            } else if (arquivoOuDiretorio.isFile()) {
                System.out.println("Tipo: É um arquivo.");
                System.out.println("Tamanho: " + arquivoOuDiretorio.length() + " bytes.");
            }
        } else {
            System.out.println("O caminho especificado não existe.");
        }

        scanner.close();
    }
}