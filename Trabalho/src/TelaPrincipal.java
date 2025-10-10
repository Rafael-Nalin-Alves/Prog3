package Trabalho.src;

import Trabalho.src.exceptions.CampoVazioException;
import Trabalho.src.model.Filme;
import Trabalho.src.model.Item;
import Trabalho.src.model.Livro;
import Trabalho.src.service.GerenciadorItens;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.List;

public class TelaPrincipal extends JFrame {

    // Gerenciador da lógica de negócio
    private final GerenciadorItens gerenciador;

    // Defina aqui a "cor exclusiva do aluno"
    // Exemplos: new Color(60, 90, 180) -> Azul
    //           new Color(0, 102, 102) -> Verde escuro
    private final Color COR_PRINCIPAL = new Color(192, 141, 167); // #c08da7
    private final Color COR_TEXTO = Color.BLACK;

    // Componentes da UI
    private JComboBox<String> tipoComboBox;
    private JTextField tituloField, buscaField;
    private JTextArea descricaoArea, resultadoArea;
    
    // Campos específicos que mudam dinamicamente
    private JPanel painelCamposEspecificos;
    private CardLayout cardLayout;
    private JTextField autorField, paginasField, diretorField, duracaoField;

    public TelaPrincipal() {
        this.gerenciador = new GerenciadorItens();

        // Configurações da janela principal
        setTitle("Sistema de Gerenciamento de Itens");
        setSize(800, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centraliza na tela
        setLayout(new BorderLayout(10, 10));

        // Inicializa e organiza os painéis
        criarComponentes();
    }

    private void criarComponentes() {
        // == PAINEL SUPERIOR (TÍTULO) ==
        JPanel painelTitulo = new JPanel();
        painelTitulo.setBackground(COR_PRINCIPAL);
        JLabel tituloLabel = new JLabel("Cadastro e Consulta");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(COR_TEXTO);
        painelTitulo.add(tituloLabel);
        add(painelTitulo, BorderLayout.NORTH);

        // == PAINEL ESQUERDO (FORMULÁRIO E AÇÕES) ==
        JPanel painelEsquerdo = new JPanel();
        painelEsquerdo.setLayout(new BoxLayout(painelEsquerdo, BoxLayout.Y_AXIS));
        painelEsquerdo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Seção de Cadastro
        painelEsquerdo.add(criarPainelCadastro());
        painelEsquerdo.add(Box.createRigidArea(new Dimension(0, 20))); // Espaçamento
        
        // Seção de Busca
        painelEsquerdo.add(criarPainelBusca());
        painelEsquerdo.add(Box.createRigidArea(new Dimension(0, 20))); // Espaçamento

        // Seção de Importar/Exportar
        painelEsquerdo.add(criarPainelArquivos());
        
        add(painelEsquerdo, BorderLayout.WEST);

        // == PAINEL CENTRAL (RESULTADOS) ==
        resultadoArea = new JTextArea("Resultados serão exibidos aqui...");
        resultadoArea.setEditable(false);
        resultadoArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultadoArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(resultadoArea);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel criarPainelCadastro() {
        JPanel painel = new JPanel();
        painel.setLayout(new GridBagLayout());
        painel.setBorder(BorderFactory.createTitledBorder("Adicionar Novo Item"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Tipo
        gbc.gridx = 0; gbc.gridy = 0;
        painel.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1;
        tipoComboBox = new JComboBox<>(new String[]{"Livro", "Filme"});
        painel.add(tipoComboBox, gbc);

        // Título
        gbc.gridx = 0; gbc.gridy = 1;
        painel.add(new JLabel("Título:"), gbc);
        gbc.gridx = 1;
        tituloField = new JTextField(20);
        painel.add(tituloField, gbc);

        // Descrição
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.NORTH;
        painel.add(new JLabel("Descrição:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.CENTER;
        descricaoArea = new JTextArea(4, 20);
        descricaoArea.setLineWrap(true);
        descricaoArea.setWrapStyleWord(true);
        painel.add(new JScrollPane(descricaoArea), gbc);

        // Painel dinâmico para campos específicos
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        criarPainelCamposDinamicos();
        painel.add(painelCamposEspecificos, gbc);
        tipoComboBox.addActionListener(e -> atualizarPainelEspecifico());

        // Botões
        gbc.gridy = 4; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.CENTER;
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        JButton adicionarButton = criarBotaoEstilizado("Adicionar");
        JButton listarButton = criarBotaoEstilizado("Listar Todos");
        painelBotoes.add(adicionarButton);
        painelBotoes.add(listarButton);
        painel.add(painelBotoes, gbc);

        // Ações dos botões
        adicionarButton.addActionListener(e -> adicionarItem());
        listarButton.addActionListener(e -> listarItens());
        
        return painel;
    }

    private void criarPainelCamposDinamicos() {
        cardLayout = new CardLayout();
        painelCamposEspecificos = new JPanel(cardLayout);

        // Painel Livro
        JPanel painelLivro = new JPanel(new GridBagLayout());
        GridBagConstraints gbcLivro = new GridBagConstraints();
        gbcLivro.insets = new Insets(2, 2, 2, 2);
        gbcLivro.fill = GridBagConstraints.HORIZONTAL;
        
        gbcLivro.gridx = 0; gbcLivro.gridy = 0;
        painelLivro.add(new JLabel("Autor:"), gbcLivro);
        gbcLivro.gridx = 1;
        autorField = new JTextField(15);
        painelLivro.add(autorField, gbcLivro);

        gbcLivro.gridx = 0; gbcLivro.gridy = 1;
        painelLivro.add(new JLabel("Nº Páginas:"), gbcLivro);
        gbcLivro.gridx = 1;
        paginasField = new JTextField(15);
        painelLivro.add(paginasField, gbcLivro);
        
        // Painel Filme
        JPanel painelFilme = new JPanel(new GridBagLayout());
        GridBagConstraints gbcFilme = new GridBagConstraints();
        gbcFilme.insets = new Insets(2, 2, 2, 2);
        gbcFilme.fill = GridBagConstraints.HORIZONTAL;

        gbcFilme.gridx = 0; gbcFilme.gridy = 0;
        painelFilme.add(new JLabel("Diretor:"), gbcFilme);
        gbcFilme.gridx = 1;
        diretorField = new JTextField(15);
        painelFilme.add(diretorField, gbcFilme);

        gbcFilme.gridx = 0; gbcFilme.gridy = 1;
        painelFilme.add(new JLabel("Duração (min):"), gbcFilme);
        gbcFilme.gridx = 1;
        duracaoField = new JTextField(15);
        painelFilme.add(duracaoField, gbcFilme);
        
        painelCamposEspecificos.add(painelLivro, "Livro");
        painelCamposEspecificos.add(painelFilme, "Filme");

        // Mostra o painel de Livro por padrão
        cardLayout.show(painelCamposEspecificos, "Livro");
    }

    private JPanel criarPainelBusca() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painel.setBorder(BorderFactory.createTitledBorder("Buscar por Título"));
        
        buscaField = new JTextField(15);
        JButton filtrarButton = criarBotaoEstilizado("Filtrar");
        
        painel.add(buscaField);
        painel.add(filtrarButton);

        filtrarButton.addActionListener(e -> filtrarItens());
        return painel;
    }
    
    private JPanel criarPainelArquivos() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createTitledBorder("Gerenciar Dados"));
        
        JButton exportarButton = criarBotaoEstilizado("Exportar Dados");
        exportarButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton importarButton = criarBotaoEstilizado("Importar Dados");
        importarButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        painel.add(exportarButton);
        painel.add(Box.createRigidArea(new Dimension(0, 5)));
        painel.add(importarButton);

        exportarButton.addActionListener(e -> exportarItens());
        importarButton.addActionListener(e -> importarItens());

        return painel;
    }

    // --- MÉTODOS DE AÇÃO ---

    private void adicionarItem() {
        try {
            String tipo = (String) tipoComboBox.getSelectedItem();
            String titulo = tituloField.getText();
            String descricao = descricaoArea.getText();
            
            if (tipo == null) return;

            if ("Livro".equals(tipo)) {
                String autor = autorField.getText();
                int paginas = Integer.parseInt(paginasField.getText());
                gerenciador.adicionarItem(new Livro(titulo, descricao, autor, paginas));
            } else { // Filme
                String diretor = diretorField.getText();
                int duracao = Integer.parseInt(duracaoField.getText());
                gerenciador.adicionarItem(new Filme(titulo, descricao, diretor, duracao));
            }

            JOptionPane.showMessageDialog(this, "Item adicionado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();

        } catch (CampoVazioException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erro de Validação", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void listarItens() {
        List<Item> todos = gerenciador.listarTodos();
        if (todos.isEmpty()) {
            resultadoArea.setText("Nenhum item cadastrado.");
            return;
        }

        StringBuilder sb = new StringBuilder("--- LISTA DE TODOS OS ITENS ---\n\n");
        for (Item item : todos) {
            sb.append(item.exibirDetalhes()).append("\n--------------------------------\n");
        }
        resultadoArea.setText(sb.toString());
        resultadoArea.setCaretPosition(0); // Rola para o topo
    }
    
    private void filtrarItens() {
        String termoBusca = buscaField.getText();
        if (termoBusca.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite um termo para a busca.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Item> encontrados = gerenciador.buscarPorTitulo(termoBusca);
        if (encontrados.isEmpty()) {
            resultadoArea.setText("Nenhum item encontrado com o título: '" + termoBusca + "'");
            return;
        }
        
        StringBuilder sb = new StringBuilder("--- RESULTADOS DA BUSCA POR '").append(termoBusca).append("' ---\n\n");
        for (Item item : encontrados) {
            sb.append(item.exibirDetalhes()).append("\n--------------------------------\n");
        }
        resultadoArea.setText(sb.toString());
        resultadoArea.setCaretPosition(0);
    }
    
    private void exportarItens() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Salvar como");
        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File arquivoParaSalvar = fileChooser.getSelectedFile();
            // Garante que o arquivo tenha a extensão .txt
            String caminho = arquivoParaSalvar.getAbsolutePath();
            if (!caminho.toLowerCase().endsWith(".txt")) {
                caminho += ".txt";
            }
            gerenciador.exportarParaArquivo(caminho);
            JOptionPane.showMessageDialog(this, "Dados exportados com sucesso!", "Exportação Concluída", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void importarItens() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Abrir arquivo de dados");
        int userSelection = fileChooser.showOpenDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File arquivoParaAbrir = fileChooser.getSelectedFile();
            gerenciador.importarDeArquivo(arquivoParaAbrir.getAbsolutePath());
            JOptionPane.showMessageDialog(this, "Dados importados! A lista foi atualizada.", "Importação Concluída", JOptionPane.INFORMATION_MESSAGE);
            listarItens(); // Atualiza a área de resultados com os novos dados
        }
    }

    // --- MÉTODOS AUXILIARES ---

    private void atualizarPainelEspecifico() {
        String tipoSelecionado = (String) tipoComboBox.getSelectedItem();
        cardLayout.show(painelCamposEspecificos, tipoSelecionado);
    }

    private void limparCampos() {
        tituloField.setText("");
        descricaoArea.setText("");
        autorField.setText("");
        paginasField.setText("");
        diretorField.setText("");
        duracaoField.setText("");
    }
    
    private JButton criarBotaoEstilizado(String texto) {
        JButton button = new JButton(texto);
        button.setBackground(COR_PRINCIPAL);
        button.setForeground(COR_TEXTO);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        // Opcional: para um look mais "flat" em alguns sistemas
        // button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }
}
