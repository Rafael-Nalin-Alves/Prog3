package Trabalho.src.model;

import Trabalho.src.exceptions.CampoVazioException;
import Trabalho.src.util.Exportavel;

import java.time.LocalDate;

/**
 * Classe abstrata base para todos os itens cadastráveis.
 * Implementa a interface Exportavel para padronizar a saída para arquivos.
 */
public abstract class Item implements Exportavel {
    private String titulo;
    private String descricao;
    private final LocalDate dataCadastro;

    public Item(String titulo, String descricao) throws CampoVazioException {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new CampoVazioException("título");
        }
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataCadastro = LocalDate.now(); // Define a data de cadastro automaticamente
    }

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) throws CampoVazioException {
         if (titulo == null || titulo.trim().isEmpty()) {
            throw new CampoVazioException("título");
        }
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    /**
     * Método abstrato que será implementado pelas subclasses para exibir
     * detalhes específicos de cada tipo de item.
     */
    public abstract String exibirDetalhes();

    /**
     * Método abstrato da interface Exportavel, a ser implementado pelas subclasses.
     */
    @Override
    public abstract String toExportFormat();

    @Override
    public String toString() {
        return "Item [Título=" + titulo + ", Data de Cadastro=" + dataCadastro + "]";
    }
}