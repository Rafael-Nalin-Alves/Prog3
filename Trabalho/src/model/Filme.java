package Trabalho.src.model;
import Trabalho.src.exceptions.CampoVazioException;

public class Filme extends Item {
    private String diretor;
    private int duracaoMinutos;

    public Filme(String titulo, String descricao, String diretor, int duracaoMinutos) throws CampoVazioException {
        super(titulo, descricao);
        if (diretor == null || diretor.trim().isEmpty()) {
            throw new CampoVazioException("diretor");
        }
         if (duracaoMinutos <= 0) {
            throw new IllegalArgumentException("A duração em minutos deve ser positiva.");
        }
        this.diretor = diretor;
        this.duracaoMinutos = duracaoMinutos;
    }

    // Getters e Setters
    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) throws CampoVazioException {
         if (diretor == null || diretor.trim().isEmpty()) {
            throw new CampoVazioException("diretor");
        }
        this.diretor = diretor;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(int duracaoMinutos) {
        if (duracaoMinutos <= 0) {
            throw new IllegalArgumentException("A duração em minutos deve ser positiva.");
        }
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public String exibirDetalhes() {
        return String.format(
            "--- Detalhes do Filme ---\n" +
            "Título: %s\n" +
            "Descrição: %s\n" +
            "Diretor: %s\n" +
            "Duração: %d minutos\n" +
            "Data de Cadastro: %s",
            getTitulo(), getDescricao(), this.diretor, this.duracaoMinutos, getDataCadastro()
        );
    }

    /**
     * Formato de exportação para Filme: TIPO;titulo;descricao;diretor;duracaoMinutos
     */
    @Override
    public String toExportFormat() {
        return String.join(";",
                "FILME",
                getTitulo(),
                getDescricao(),
                this.diretor,
                String.valueOf(this.duracaoMinutos)
        );
    }
}