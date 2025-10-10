package Trabalho.src;

import Trabalho.src.exceptions.CampoVazioException;
import Trabalho.src.model.Filme;
import Trabalho.src.model.Item;
import Trabalho.src.model.Livro;
import Trabalho.src.service.GerenciadorItens;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        GerenciadorItens gerenciador = new GerenciadorItens();
        String nomeArquivo = "biblioteca.txt";

        System.out.println("--- Adicionando Itens Iniciais ---");
        try {
            gerenciador.adicionarItem(new Livro("O Senhor dos Anéis", "A jornada de Frodo para destruir o anel.", "J.R.R. Tolkien", 1200));
            gerenciador.adicionarItem(new Filme("Interestelar", "Uma equipe de exploradores viaja através de um buraco de minhoca.", "Christopher Nolan", 169));
            gerenciador.adicionarItem(new Livro("Duna", "A história de Paul Atreides no planeta deserto de Arrakis.", "Frank Herbert", 688));
            gerenciador.adicionarItem(new Filme("O Poderoso Chefão", "A saga da família Corleone.", "Francis Ford Coppola", 175));
            gerenciador.adicionarItem(new Livro("O Guia do Mochileiro das Galáxias", "Aventura cômica de ficção científica.", "Douglas Adams", 208));
        } catch (CampoVazioException | IllegalArgumentException e) {
            System.err.println("Erro ao cadastrar item: " + e.getMessage());
        }

        System.out.println("\n--- Listando Itens Antes da Exportação (Ordenado por Título) ---");
        gerenciador.listarTodos().forEach(item -> System.out.println("- " + item.getTitulo()));
        
        // Teste de Exportação
        System.out.println("\n--- Exportando Itens para o Arquivo ---");
        gerenciador.exportarParaArquivo(nomeArquivo);

        // Teste de Importação
        System.out.println("\n--- Importando Itens do Arquivo (a lista atual será substituída) ---");
        gerenciador.importarDeArquivo(nomeArquivo);

        System.out.println("\n--- Listando Itens Após a Importação (Ordenado por Título) ---");
        List<Item> todos = gerenciador.listarTodos();
        todos.forEach(item -> System.out.println("- " + item.getTitulo()));

        System.out.println("\n--- Verificando a Contagem por Tipo Após a Importação ---");
        Map<String, Long> contagem = gerenciador.contarPorTipo();
        contagem.forEach((tipo, quantidade) -> System.out.println(tipo + ": " + quantidade));
    }
}
