package Trabalho.src.model;

import Trabalho.src.exceptions.CampoVazioException;

public class Livro extends Item {
    private String autor;
    private int numeroPaginas;

    public Livro(String titulo, String descricao, String autor, int numeroPaginas) throws CampoVazioException {
        super(titulo, descricao);
        if (autor == null || autor.trim().isEmpty()) {
            throw new CampoVazioException("autor");
        }
        if (numeroPaginas <= 0) {
            throw new IllegalArgumentException("O número de páginas deve ser positivo.");
        }
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    // Getters e Setters
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) throws CampoVazioException {
        if (autor == null || autor.trim().isEmpty()) {
            throw new CampoVazioException("autor");
        }
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
         if (numeroPaginas <= 0) {
            throw new IllegalArgumentException("O número de páginas deve ser positivo.");
        }
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public String exibirDetalhes() {
        return String.format(
            "--- Detalhes do Livro ---\n" +
            "Título: %s\n" +
            "Descrição: %s\n" +
            "Autor: %s\n" +
            "Nº de Páginas: %d\n" +
            "Data de Cadastro: %s",
            getTitulo(), getDescricao(), this.autor, this.numeroPaginas, getDataCadastro()
        );
    }

    /**
     * Formato de exportação para Livro: TIPO;titulo;descricao;autor;numeroPaginas
     */
    @Override
    public String toExportFormat() {
        return String.join(";",
                "LIVRO",
                getTitulo(),
                getDescricao(),
                this.autor,
                String.valueOf(this.numeroPaginas)
        );
    }
}
