package Trabalho.src.exceptions;

/**
 * Exceção personalizada para campos que não podem ser vazios.
 */
public class CampoVazioException extends Exception {
    public CampoVazioException(String nomeDoCampo) {
        super("O campo '" + nomeDoCampo + "' não pode estar vazio.");
    }
}