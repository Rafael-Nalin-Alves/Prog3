package Trabalho.src.service;

import Trabalho.src.exceptions.CampoVazioException;
import Trabalho.src.model.Filme;
import Trabalho.src.model.Item;
import Trabalho.src.model.Livro;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GerenciadorItens {
    private List<Item> itens;

    public GerenciadorItens() {
        this.itens = new ArrayList<>();
    }

    /**
     * Adiciona um novo item à lista.
     */
    public void adicionarItem(Item item) {
        if (item == null) {
            System.out.println("Erro: Não é possível adicionar um item nulo.");
            return;
        }
        this.itens.add(item);
        System.out.println("'" + item.getTitulo() + "' adicionado com sucesso!");
    }

    /**
     * Retorna uma lista com todos os itens, ordenados alfabeticamente por título.
     */
    public List<Item> listarTodos() {
        List<Item> listaOrdenada = new ArrayList<>(this.itens);
        listaOrdenada.sort(Comparator.comparing(Item::getTitulo));
        return listaOrdenada;
    }

    /**
     * Busca itens cujo título contenha o termo pesquisado (case-insensitive).
     */
    public List<Item> buscarPorTitulo(String titulo) {
        return this.itens.stream()
                .filter(item -> item.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Conta a quantidade de itens de cada tipo (Livro, Filme, etc.).
     */
    public Map<String, Long> contarPorTipo() {
        return this.itens.stream()
                .collect(Collectors.groupingBy(item -> item.getClass().getSimpleName(), Collectors.counting()));
    }

    /**
     * Exporta a lista de itens para um arquivo de texto.
     */
    public void exportarParaArquivo(String caminho) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminho))) {
            for (Item item : this.itens) {
                writer.write(item.toExportFormat());
                writer.newLine();
            }
            System.out.println("Itens exportados com sucesso para '" + caminho + "'!");
        } catch (IOException e) {
            System.err.println("Erro de E/S ao exportar para o arquivo: " + e.getMessage());
        }
    }

    /**
     * Importa itens de um arquivo de texto, limpando a lista atual.
     */
    public void importarDeArquivo(String caminho) {
        List<Item> itensImportados = new ArrayList<>();
        File arquivo = new File(caminho);

        if (!arquivo.exists()) {
            System.err.println("Erro: O arquivo de importação '" + caminho + "' não foi encontrado.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            int numeroLinha = 1;
            while ((linha = reader.readLine()) != null) {
                try {
                    String[] campos = linha.split(";", 5);
                    if (campos.length < 5) {
                        System.err.println("Aviso: Linha " + numeroLinha + " ignorada (formato inválido).");
                        continue;
                    }

                    String tipo = campos[0];
                    String titulo = campos[1];
                    String descricao = campos[2];
                    
                    Item novoItem = null;
                    if ("LIVRO".equalsIgnoreCase(tipo)) {
                        String autor = campos[3];
                        int paginas = Integer.parseInt(campos[4]);
                        novoItem = new Livro(titulo, descricao, autor, paginas);
                    } else if ("FILME".equalsIgnoreCase(tipo)) {
                        String diretor = campos[3];
                        int minutos = Integer.parseInt(campos[4]);
                        novoItem = new Filme(titulo, descricao, diretor, minutos);
                    } else {
                         System.err.println("Aviso: Linha " + numeroLinha + " ignorada (tipo '" + tipo + "' desconhecido).");
                    }

                    if (novoItem != null) {
                        itensImportados.add(novoItem);
                    }
                } catch (CampoVazioException | IllegalArgumentException e) {
                     System.err.println("Aviso: Erro ao processar linha " + numeroLinha + " - " + e.getMessage() + ". Item ignorado.");
                }
                numeroLinha++;
            }
            
            this.itens = itensImportados; // Substitui a lista antiga pela nova
            System.out.println(itensImportados.size() + " itens importados com sucesso de '" + caminho + "'!");

        } catch (IOException e) {
            System.err.println("Erro de E/S ao importar do arquivo: " + e.getMessage());
        }
    }
}