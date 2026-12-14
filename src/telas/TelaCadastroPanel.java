package telas;

import main.components.TelaBaseMenu;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class TelaCadastroPanel extends TelaBaseMenu {

    public static final Color COR_PRIMARIA = new Color(82, 107, 84);
    public static final Color COR_SECUNDARIA = new Color(176, 202, 162);
    public static final Color COR_TEXTO_ESCURO = new Color(45, 60, 47);

    private final JTextField campoTitulo;
    private final JComboBox<String> comboPrioridade;
    private final JTextField campoPrazo;
    private final JTextArea areaDescricao;
    private final JLabel lblFeedback;
    private final Consumer<TarefaItem> aoCadastrarTarefa;
    private final Estruturas.Lista<TarefaItem> tarefas;
    private final DefaultListModel<String> modeloCadastradas = new DefaultListModel<>();

    public TelaCadastroPanel(Consumer<String> aoNavegar, Consumer<TarefaItem> aoCadastrarTarefa,
                             Estruturas.Lista<TarefaItem> tarefas) {
        super("/image/Principal.png", aoNavegar);
        this.aoCadastrarTarefa = aoCadastrarTarefa;
        this.tarefas = tarefas;

        areaConteudo.setLayout(new BorderLayout(0, 18));
        areaConteudo.setBorder(BorderFactory.createEmptyBorder(0, 40, 36, 40));

        JLabel tituloCad = new JLabel("CADASTRO", SwingConstants.CENTER);
        tituloCad.setFont(new Font("Arial", Font.BOLD, 24));
        tituloCad.setForeground(new Color(82, 107, 84));
        tituloCad.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        areaConteudo.add(tituloCad, BorderLayout.NORTH);

        // Formulário central organizado em grade
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 6, 8, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font fonteLabel = new Font("Arial", Font.BOLD, 14);
        Font fonteCampo = new Font("Arial", Font.PLAIN, 15);

        // Campo: Título da tarefa
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        JLabel lblTitulo = new JLabel("Título:");
        lblTitulo.setFont(fonteLabel);
        lblTitulo.setForeground(COR_TEXTO_ESCURO);
        formulario.add(lblTitulo, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        campoTitulo = new JTextField();
        campoTitulo.setFont(fonteCampo);
        campoTitulo.setPreferredSize(new Dimension(0, 38));
        formulario.add(campoTitulo, gbc);

        // Campo: Prioridade
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        JLabel lblPrioridade = new JLabel("Prioridade:");
        lblPrioridade.setFont(fonteLabel);
        lblPrioridade.setForeground(COR_TEXTO_ESCURO);
        formulario.add(lblPrioridade, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        comboPrioridade = new JComboBox<>(new String[]{"Alta", "Média", "Baixa"});
        comboPrioridade.setFont(new Font("Arial", Font.PLAIN, 14));
        comboPrioridade.setBackground(Color.WHITE);
        comboPrioridade.setForeground(COR_TEXTO_ESCURO);
        comboPrioridade.setPreferredSize(new Dimension(235, 36));
        comboPrioridade.setMinimumSize(new Dimension(235, 36));
        comboPrioridade.setMaximumSize(new Dimension(235, 36));
        comboPrioridade.setFocusable(false);
        comboPrioridade.setCursor(new Cursor(Cursor.HAND_CURSOR));
        comboPrioridade.setBorder(BorderFactory.createLineBorder(COR_SECUNDARIA, 1));

        comboPrioridade.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton botao = new JButton("▾");
                botao.setFont(new Font("Arial", Font.BOLD, 12));
                botao.setForeground(COR_PRIMARIA);
                botao.setBackground(Color.WHITE);
                botao.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 8));
                botao.setFocusPainted(false);
                botao.setContentAreaFilled(false);
                return botao;
            }
        });

        comboPrioridade.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel item = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                item.setFont(new Font("Arial", Font.PLAIN, 14));
                item.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

                if (isSelected) {
                    item.setBackground(COR_PRIMARIA);
                    item.setForeground(Color.WHITE);
                } else {
                    item.setBackground(Color.WHITE);
                    item.setForeground(COR_TEXTO_ESCURO);
                }
                return item;
            }
        });
        formulario.add(comboPrioridade, gbc);

        // Campo: Prazo / Data
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        JLabel lblPrazo = new JLabel("Prazo / Data:");
        lblPrazo.setFont(fonteLabel);
        lblPrazo.setForeground(COR_TEXTO_ESCURO);
        formulario.add(lblPrazo, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        campoPrazo = new JTextField();
        campoPrazo.setFont(fonteCampo);
        campoPrazo.setPreferredSize(new Dimension(0, 38));
        campoPrazo.setToolTipText("Ex.: 20/12/2026 ou Hoje");
        formulario.add(campoPrazo, gbc);

        // Campo: Descrição / Observações
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        JLabel lblDescricao = new JLabel("Descrição:");
        lblDescricao.setFont(fonteLabel);
        lblDescricao.setForeground(COR_TEXTO_ESCURO);
        formulario.add(lblDescricao, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        areaDescricao = new JTextArea(4, 20);
        areaDescricao.setFont(fonteCampo);
        areaDescricao.setLineWrap(true);
        areaDescricao.setWrapStyleWord(true);

        JScrollPane scrollDescricao = new JScrollPane(areaDescricao);
        scrollDescricao.setBorder(BorderFactory.createLineBorder(COR_SECUNDARIA, 1));
        formulario.add(scrollDescricao, gbc);

        areaConteudo.add(formulario, BorderLayout.CENTER);

        // Rodapé: Mensagem de feedback + Botões Salvar e Limpar
        JPanel rodape = new JPanel();
        rodape.setLayout(new BoxLayout(rodape, BoxLayout.Y_AXIS));
        rodape.setOpaque(false);

        lblFeedback = new JLabel(" ");
        lblFeedback.setFont(new Font("Arial", Font.BOLD, 13));
        lblFeedback.setForeground(COR_PRIMARIA);
        lblFeedback.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 8));
        painelBotoes.setOpaque(false);

        JButton btnSalvar = criarBotao("Salvar Tarefa", COR_PRIMARIA, Color.WHITE);
        JButton btnLimpar = criarBotao("Limpar Campos", COR_SECUNDARIA, COR_TEXTO_ESCURO);

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnLimpar);

        JScrollPane scrollCadastradas = new JScrollPane(new JList<>(modeloCadastradas));
        scrollCadastradas.setPreferredSize(new Dimension(0, 150));
        rodape.add(scrollCadastradas);
        rodape.add(lblFeedback);
        rodape.add(painelBotoes);
        areaConteudo.add(rodape, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> salvarTarefa());
        btnLimpar.addActionListener(e -> limparCampos(true));
    }

    private JButton criarBotao(String texto, Color fundo, Color textoCor) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setBackground(fundo);
        botao.setForeground(textoCor);
        botao.setPreferredSize(new Dimension(160, 40));
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private void salvarTarefa() {
        String tituloTarefa = campoTitulo.getText().trim();
        String prioridade = (String) comboPrioridade.getSelectedItem();
        String prazo = campoPrazo.getText().trim();
        String descricao = areaDescricao.getText().trim();

        if (tituloTarefa.isEmpty()) {
            lblFeedback.setForeground(new Color(165, 42, 42));
            lblFeedback.setText("Informe pelo menos o título da tarefa.");
            campoTitulo.requestFocus();
            return;
        }

        if (prazo.equalsIgnoreCase("hoje")) {
            prazo = java.time.LocalDate.now().format(FORMATO);
        }

        if (!prazo.isEmpty() && converterData(prazo).equals(java.time.LocalDate.MAX)) {
            lblFeedback.setForeground(new Color(165, 42, 42));
            lblFeedback.setText("Use o prazo no formato dd/mm/aaaa ou Hoje.");
            return;
        }

        if (prazo.isEmpty()) {
            prazo = "Sem prazo";
        }

        TarefaItem novaTarefa = new TarefaItem(tituloTarefa, prioridade, prazo, descricao);
        if (aoCadastrarTarefa != null) {
            aoCadastrarTarefa.accept(novaTarefa);
        }

        limparCampos(false);
        atualizarLista();
        lblFeedback.setForeground(COR_PRIMARIA);
        lblFeedback.setText("Tarefa cadastrada e enviada para a lista!");
    }

    public void atualizarLista() {
        modeloCadastradas.clear();
        for (TarefaItem item : tarefas) {
            modeloCadastradas.addElement(item.formatarResumo());
        }
    }

    private static final java.time.format.DateTimeFormatter FORMATO = java.time.format.DateTimeFormatter
            .ofPattern("d/M/uuuu").withResolverStyle(java.time.format.ResolverStyle.STRICT);

    // texto que não é data vai para o fim da ordenação
    public static java.time.LocalDate converterData(String prazo) {
        try {
            return java.time.LocalDate.parse(prazo, FORMATO);
        } catch (java.time.format.DateTimeParseException e) {
            return java.time.LocalDate.MAX;
        }
    }

    private void limparCampos(boolean limparMensagem) {
        campoTitulo.setText("");
        comboPrioridade.setSelectedIndex(0);
        campoPrazo.setText("");
        areaDescricao.setText("");
        if (limparMensagem) {
            lblFeedback.setText(" ");
        }
    }

    public static class TarefaItem {
        private final String titulo;
        private final String prioridade;
        private final String prazo;
        private final String descricao;

        public TarefaItem(String titulo, String prioridade, String prazo, String descricao) {
            this.titulo = titulo;
            this.prioridade = prioridade;
            this.prazo = prazo;
            this.descricao = descricao;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getPrioridade() {
            return prioridade;
        }

        public String getPrazo() {
            return prazo;
        }

        public String getDescricao() {
            return descricao;
        }

        public String formatarResumo() {
            String base = prioridade + " | " + titulo + " (" + prazo + ")";
            if (descricao != null && !descricao.isBlank()) {
                return base + " - " + descricao;
            }
            return base;
        }
    }
}