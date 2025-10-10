package Trabalho.src;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        // Garante que a GUI seja criada na thread de eventos da AWT
        SwingUtilities.invokeLater(() -> {
            TelaPrincipal tela = new TelaPrincipal();
            tela.setVisible(true);
        });
    }
}
