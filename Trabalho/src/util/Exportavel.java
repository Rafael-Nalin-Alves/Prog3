package Trabalho.src.util;

/**
 * Interface para objetos que podem ser exportados para um formato de texto (CSV).
 */
public interface Exportavel {
    /**
     * Retorna uma representação do objeto em formato String, com campos separados por ';'.
     * @return String formatada para exportação.
     */
    String toExportFormat();
}