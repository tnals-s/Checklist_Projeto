package main;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.function.Consumer;

import main.components.*;
import telas.Estruturas.*;
import telas.TelaCadastroPanel;
import telas.TelaFocoPanel;
import telas.TelaHistoricoPanel;

public class MenuPrincipal extends JFrame {

    // gerenciador de telas ("Baralho de Cartas")
    private final CardLayout cardLayout;
    private final JPanel painelPrincipal;

    public MenuPrincipal() {
        // configurações básicas da janela (JFrame)
        setTitle("Taskflow - Checklist");
        setSize(1080, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // inicializando o CardLayout
        cardLayout = new CardLayout();
        painelPrincipal = new JPanel(cardLayout);

        Consumer<String> navegarPara = destino -> cardLayout.show(painelPrincipal, destino);

        criarTelaInicial(navegarPara);

        Lista<TelaCadastroPanel.TarefaItem> tarefas = new Lista<>();
        Fila<TelaCadastroPanel.TarefaItem> fila = new Fila<>();
        Pilha<TelaCadastroPanel.TarefaItem> concluidas = new Pilha<>();

        TelaOrdenacaoPanel telaOrdenacao = new TelaOrdenacaoPanel(navegarPara, tarefas);
        TelaFocoPanel telaFoco = new TelaFocoPanel(navegarPara, tarefas, fila, concluidas);
       // TelaHistoricoPanel telaHistorico = new TelaHistoricoPanel(navegarPara, tarefas, fila, concluidas);
        TelaCadastroPanel telaCadastro = new TelaCadastroPanel(navegarPara, novaTarefa -> {
            tarefas.adicionar(novaTarefa);
            fila.enfileirar(novaTarefa);
        }, tarefas);

        // recarrega os dados sempre que a tela aparece
        aoMostrar(telaOrdenacao, telaOrdenacao::atualizarLista);
        aoMostrar(telaCadastro, telaCadastro::atualizarLista);
        aoMostrar(telaFoco, telaFoco::atualizarFoco);
       // aoMostrar(telaHistorico, telaHistorico::atualizarHistorico);

        painelPrincipal.add(telaOrdenacao, "Ordenacao");
        painelPrincipal.add(telaCadastro, "Cadastro");
        painelPrincipal.add(telaFoco, "Foco");
        //painelPrincipal.add(telaHistorico, "Historico");

        // adiciona o painel principal na janela
        add(painelPrincipal);
    }

    private void aoMostrar(JPanel tela, Runnable atualizar) {
        tela.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                atualizar.run();
            }
        });
    }

    private void criarTelaInicial(Consumer<String> navegarPara) {
        JPanel telaInicio = new JPanel() {
            private final Image imagemFundo;

            {
                URL url = getClass().getResource("/image/TASKFLOW.png");
                imagemFundo = (url != null) ? new ImageIcon(url).getImage() : null;
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (imagemFundo != null) {
                    g.drawImage(imagemFundo, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };

        telaInicio.setLayout(null);

        JButton btnIniciar = new JButton();
        btnIniciar.setOpaque(false);
        btnIniciar.setContentAreaFilled(false);
        btnIniciar.setBorderPainted(false);
        btnIniciar.setFocusPainted(false);
        btnIniciar.setBounds(430, 400, 300, 100);
        btnIniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnIniciar.addActionListener(e -> navegarPara.accept("Ordenacao"));

        telaInicio.add(btnIniciar);
        painelPrincipal.add(telaInicio, "Inicio");
    }

    private static class TelaOrdenacaoPanel extends TelaBaseMenu {

        private final JTextField campoBusca;
        private final JComboBox<String> comboOrdenacao;
        private final DefaultListModel<String> modeloLista;
        private final JList<String> listaTarefas;
        private final Lista<TelaCadastroPanel.TarefaItem> tarefasFonte;

        public TelaOrdenacaoPanel(Consumer<String> aoNavegar, Lista<TelaCadastroPanel.TarefaItem> tarefasFonte) {
            super("/image/Principal.png", aoNavegar);
            this.tarefasFonte = tarefasFonte;

            // Espaçamento interno da área direita
            areaConteudo.setBorder(BorderFactory.createEmptyBorder(24, 32, 32, 32));

            // 1. Painel superior: Título + Busca + Ordenação
            JPanel topo = new JPanel();
            topo.setLayout(new BoxLayout(topo, BoxLayout.Y_AXIS));
            topo.setOpaque(false);

            JLabel titulo = new JLabel("TAREFAS");
            titulo.setFont(new Font("Arial", Font.BOLD, 24));
            titulo.setForeground(new Color(82, 107, 84));
            titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
            titulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, titulo.getPreferredSize().height));
            titulo.setHorizontalAlignment(SwingConstants.CENTER);
            titulo.setBorder(BorderFactory.createEmptyBorder(26, 0, 0, 0));

            // Linha de busca
            JPanel painelBusca = new JPanel(new BorderLayout(10, 0));
            painelBusca.setOpaque(false);
            painelBusca.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
            painelBusca.setAlignmentX(Component.LEFT_ALIGNMENT);

            campoBusca = new JTextField();
            campoBusca.setFont(new Font("Arial", Font.PLAIN, 15));
            campoBusca.setToolTipText("Digite para buscar por título, prioridade, prazo ou descrição...");

            Dimension tamanhoBotaoBusca = new Dimension(100, 36);

            JButton btnBuscar = new JButton("Buscar");
            btnBuscar.setFont(new Font("Arial", Font.BOLD, 14));
            btnBuscar.setBackground(new Color(82, 107, 84));
            btnBuscar.setForeground(Color.WHITE);
            btnBuscar.setPreferredSize(tamanhoBotaoBusca);
            btnBuscar.setFocusPainted(false);
            btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JButton btnLimpar = new JButton("Limpar");
            btnLimpar.setFont(new Font("Arial", Font.BOLD, 14));
            btnLimpar.setBackground(new Color(176, 202, 162));
            btnLimpar.setForeground(new Color(45, 60, 47));
            btnLimpar.setPreferredSize(tamanhoBotaoBusca);
            btnLimpar.setFocusPainted(false);
            btnLimpar.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JPanel botoesBusca = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
            botoesBusca.setOpaque(false);
            botoesBusca.add(btnBuscar);
            botoesBusca.add(btnLimpar);

            painelBusca.add(campoBusca, BorderLayout.CENTER);
            painelBusca.add(botoesBusca, BorderLayout.EAST);

            // Linha de ordenação
            JPanel painelControles = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
            painelControles.setOpaque(false);
            painelControles.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel lblOrdenar = new JLabel("Ordenar por:");
            lblOrdenar.setFont(new Font("Arial", Font.BOLD, 14));
            lblOrdenar.setForeground(new Color(60, 75, 62));

            comboOrdenacao = new JComboBox<>(new String[]{
                    "Prioridade (Alta -> Baixa)",
                    "Prazo / Data"
            });
            comboOrdenacao.setFont(new Font("Arial", Font.PLAIN, 14));
            comboOrdenacao.setBackground(Color.WHITE);
            comboOrdenacao.setForeground(new Color(45, 60, 47));
            comboOrdenacao.setPreferredSize(new Dimension(235, 36));
            comboOrdenacao.setFocusable(false);
            comboOrdenacao.setCursor(new Cursor(Cursor.HAND_CURSOR));
            comboOrdenacao.setBorder(BorderFactory.createLineBorder(new Color(176, 202, 162), 1));

            comboOrdenacao.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {
                @Override
                protected JButton createArrowButton() {
                    JButton botao = new JButton("▾");
                    botao.setFont(new Font("Arial", Font.BOLD, 12));
                    botao.setForeground(new Color(82, 107, 84));
                    botao.setBackground(Color.WHITE);
                    botao.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 8));
                    botao.setFocusPainted(false);
                    botao.setContentAreaFilled(false);
                    return botao;
                }
            });

            comboOrdenacao.setRenderer(new DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(
                        JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                    JLabel item = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                    item.setFont(new Font("Arial", Font.PLAIN, 14));
                    item.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

                    if (isSelected) {
                        item.setBackground(new Color(82, 107, 84));
                        item.setForeground(Color.WHITE);
                    } else {
                        item.setBackground(Color.WHITE);
                        item.setForeground(new Color(45, 60, 47));
                    }
                    return item;
                }
            });

            painelControles.add(lblOrdenar);
            painelControles.add(comboOrdenacao);

            topo.add(titulo);
            topo.add(Box.createRigidArea(new Dimension(0, 16)));
            topo.add(painelBusca);
            topo.add(Box.createRigidArea(new Dimension(0, 12)));
            topo.add(painelControles);
            topo.add(Box.createRigidArea(new Dimension(0, 16)));

            areaConteudo.add(topo, BorderLayout.NORTH);

            // 2. Área central: Lista com rolagem e sem borda
            modeloLista = new DefaultListModel<>();
            listaTarefas = new JList<>(modeloLista);
            listaTarefas.setFont(new Font("Arial", Font.PLAIN, 15));
            listaTarefas.setFixedCellHeight(42);
            listaTarefas.setOpaque(false);

            JScrollPane scrollLista = new JScrollPane(listaTarefas);
            scrollLista.setBorder(BorderFactory.createEmptyBorder());
            scrollLista.setOpaque(false);
            scrollLista.getViewport().setOpaque(false);
            areaConteudo.add(scrollLista, BorderLayout.CENTER);

            // Eventos de busca e ordenação
            btnBuscar.addActionListener(e -> aplicarFiltroEOrdenacao());
            btnLimpar.addActionListener(e -> {
                campoBusca.setText("");
                aplicarFiltroEOrdenacao();
            });
            comboOrdenacao.addActionListener(e -> aplicarFiltroEOrdenacao());

            atualizarLista();
        }

        public void atualizarLista() {
            aplicarFiltroEOrdenacao();
        }

        private void aplicarFiltroEOrdenacao() {
            String termo = campoBusca.getText().trim().toLowerCase();
            String criterio = (String) comboOrdenacao.getSelectedItem();

            TelaCadastroPanel.TarefaItem[] achadas = new TelaCadastroPanel.TarefaItem[tarefasFonte.tamanho()];
            int total = 0;

            // BUSCA SEQUENCIAL
            for (TelaCadastroPanel.TarefaItem tarefa : tarefasFonte) {
                String textoBusca = (
                        tarefa.getTitulo() + " " +
                                tarefa.getPrioridade() + " " +
                                tarefa.getPrazo() + " " +
                                tarefa.getDescricao()
                ).toLowerCase();

                if (termo.isEmpty() || textoBusca.contains(termo)) {
                    achadas[total++] = tarefa;
                }
            }

            insertionSort(achadas, total, "Prazo / Data".equals(criterio));

            modeloLista.clear();
            for (int i = 0; i < total; i++) {
                modeloLista.addElement(achadas[i].formatarResumo());
            }
        }

        // ORDENAÇÃO: Insertion Sort
        private void insertionSort(TelaCadastroPanel.TarefaItem[] v, int n, boolean porPrazo) {
            for (int i = 1; i < n; i++) {
                TelaCadastroPanel.TarefaItem chave = v[i];
                int j = i - 1;
                while (j >= 0 && vemDepois(v[j], chave, porPrazo)) {
                    v[j + 1] = v[j];
                    j--;
                }
                v[j + 1] = chave;
            }
        }

        private boolean vemDepois(TelaCadastroPanel.TarefaItem a, TelaCadastroPanel.TarefaItem b, boolean porPrazo) {
            if (porPrazo) {
                return TelaCadastroPanel.converterData(a.getPrazo())
                        .isAfter(TelaCadastroPanel.converterData(b.getPrazo()));
            }
            return pesoPrioridade(a.getPrioridade()) < pesoPrioridade(b.getPrioridade());
        }

        private int pesoPrioridade(String prioridade) {
            if (prioridade == null) {
                return 1;
            }
            return switch (prioridade.toLowerCase()) {
                case "alta" -> 3;
                case "média", "media" -> 2;
                default -> 1;
            };
        }
    }

    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "1.0");

        SwingUtilities.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }
}