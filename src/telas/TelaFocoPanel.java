package telas;

import main.components.TelaBaseMenu;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class TelaFocoPanel extends TelaBaseMenu {

    public static final Color COR_PRIMARIA = new Color(82, 107, 84);
    public static final Color COR_SECUNDARIA = new Color(176, 202, 162);
    public static final Color COR_TEXTO_ESCURO = new Color(45, 60, 47);

    private final Estruturas.Lista<TelaCadastroPanel.TarefaItem> tarefas;
    private final Estruturas.Fila<TelaCadastroPanel.TarefaItem> fila;
    private final Estruturas.Pilha<TelaCadastroPanel.TarefaItem> concluidas;
    private final DefaultListModel<String> modeloFila;
    private final JList<String> listaFila;

    private final JLabel lblTarefaAtual;
    private final JLabel lblMetaAtual;
    private final JTextArea areaDescricaoAtual;
    private final JLabel lblFeedback;

    public TelaFocoPanel(Consumer<String> aoNavegar, Estruturas.Lista<TelaCadastroPanel.TarefaItem> tarefas,
                         Estruturas.Fila<TelaCadastroPanel.TarefaItem> fila, Estruturas.Pilha<TelaCadastroPanel.TarefaItem> concluidas) {
        super("/image/Principal.png", aoNavegar);
        this.tarefas = tarefas;
        this.fila = fila;
        this.concluidas = concluidas;

        areaConteudo.setLayout(new BorderLayout(0, 18));
        areaConteudo.setBorder(BorderFactory.createEmptyBorder(0, 36, 32, 36));

        // Título no topo seguindo o padrão das telas
        JLabel tituloFoco = new JLabel("FOCO DO DIA", SwingConstants.CENTER);
        tituloFoco.setFont(new Font("Arial", Font.BOLD, 24));
        tituloFoco.setForeground(COR_PRIMARIA);
        tituloFoco.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));
        areaConteudo.add(tituloFoco, BorderLayout.NORTH);

        // Área central: Cartão da tarefa em foco + Próximas tarefas
        JPanel centro = new JPanel();
        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));
        centro.setOpaque(false);

        JPanel cartaoFoco = new JPanel();
        cartaoFoco.setLayout(new BoxLayout(cartaoFoco, BoxLayout.Y_AXIS));
        cartaoFoco.setOpaque(true);
        cartaoFoco.setBackground(Color.WHITE);
        cartaoFoco.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_SECUNDARIA, 1),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));
        cartaoFoco.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblRotuloDestaque = new JLabel("TAREFA ATUAL");
        lblRotuloDestaque.setFont(new Font("Arial", Font.BOLD, 12));
        lblRotuloDestaque.setForeground(COR_PRIMARIA);
        lblRotuloDestaque.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblTarefaAtual = new JLabel("Nenhuma tarefa em foco no momento");
        lblTarefaAtual.setFont(new Font("Arial", Font.BOLD, 18));
        lblTarefaAtual.setForeground(COR_TEXTO_ESCURO);
        lblTarefaAtual.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblMetaAtual = new JLabel("Prioridade: —   |   Prazo: —");
        lblMetaAtual.setFont(new Font("Arial", Font.PLAIN, 13));
        lblMetaAtual.setForeground(new Color(82, 107, 84));
        lblMetaAtual.setAlignmentX(Component.LEFT_ALIGNMENT);

        areaDescricaoAtual = new JTextArea(3, 25);
        areaDescricaoAtual.setFont(new Font("Arial", Font.PLAIN, 14));
        areaDescricaoAtual.setForeground(COR_TEXTO_ESCURO);
        areaDescricaoAtual.setBackground(Color.WHITE);
        areaDescricaoAtual.setLineWrap(true);
        areaDescricaoAtual.setWrapStyleWord(true);
        areaDescricaoAtual.setEditable(false);
        areaDescricaoAtual.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        areaDescricaoAtual.setAlignmentX(Component.LEFT_ALIGNMENT);

        cartaoFoco.add(lblRotuloDestaque);
        cartaoFoco.add(Box.createRigidArea(new Dimension(0, 6)));
        cartaoFoco.add(lblTarefaAtual);
        cartaoFoco.add(Box.createRigidArea(new Dimension(0, 4)));
        cartaoFoco.add(lblMetaAtual);
        cartaoFoco.add(areaDescricaoAtual);

        JLabel lblProximas = new JLabel("Fila de tarefas do dia:");
        lblProximas.setFont(new Font("Arial", Font.BOLD, 14));
        lblProximas.setForeground(COR_TEXTO_ESCURO);
        lblProximas.setAlignmentX(Component.LEFT_ALIGNMENT);

        modeloFila = new DefaultListModel<>();
        listaFila = new JList<>(modeloFila);
        listaFila.setFont(new Font("Arial", Font.PLAIN, 14));
        listaFila.setFixedCellHeight(36);
        listaFila.setOpaque(false);

        JScrollPane scrollFila = new JScrollPane(listaFila);
        scrollFila.setBorder(BorderFactory.createEmptyBorder());
        scrollFila.setOpaque(false);
        scrollFila.getViewport().setOpaque(false);
        scrollFila.setAlignmentX(Component.LEFT_ALIGNMENT);

        centro.add(cartaoFoco);
        centro.add(Box.createRigidArea(new Dimension(0, 16)));
        centro.add(lblProximas);
        centro.add(Box.createRigidArea(new Dimension(0, 8)));
        centro.add(scrollFila);

        areaConteudo.add(centro, BorderLayout.CENTER);

        // Rodapé: Feedback + Botões de ação
        JPanel rodape = new JPanel();
        rodape.setLayout(new BoxLayout(rodape, BoxLayout.Y_AXIS));
        rodape.setOpaque(false);

        lblFeedback = new JLabel(" ");
        lblFeedback.setFont(new Font("Arial", Font.BOLD, 13));
        lblFeedback.setForeground(COR_PRIMARIA);
        lblFeedback.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        painelBotoes.setOpaque(false);

        JButton btnConcluir = criarBotao("Concluir Tarefa", COR_PRIMARIA, Color.WHITE);
        JButton btnProxima = criarBotao("Próxima Tarefa", COR_SECUNDARIA, COR_TEXTO_ESCURO);

        painelBotoes.add(btnConcluir);
        painelBotoes.add(btnProxima);

        rodape.add(lblFeedback);
        rodape.add(painelBotoes);
        areaConteudo.add(rodape, BorderLayout.SOUTH);

        btnConcluir.addActionListener(e -> concluirTarefaAtual());
        btnProxima.addActionListener(e -> proximaTarefa());

        atualizarFoco();
    }

    private JButton criarBotao(String texto, Color fundo, Color textoCor) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.BOLD, 13));
        botao.setBackground(fundo);
        botao.setForeground(textoCor);
        botao.setPreferredSize(new Dimension(150, 38));
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    public void atualizarFoco() {
        modeloFila.clear();
        TelaCadastroPanel.TarefaItem atual = fila.frente();

        if (atual == null) {
            lblTarefaAtual.setText("Nenhuma tarefa em foco no momento");
            lblMetaAtual.setText("Prioridade: —   |   Prazo: —");
            areaDescricaoAtual.setText("Cadastre tarefas na tela de Cadastro para começar seu foco do dia.");
            return;
        }

        lblTarefaAtual.setText(atual.getTitulo());
        lblMetaAtual.setText("Prioridade: " + atual.getPrioridade() + "   |   Prazo: " + atual.getPrazo());
        String desc = atual.getDescricao();
        areaDescricaoAtual.setText(desc.isBlank() ? "Sem descrição adicional." : desc);

        for (TelaCadastroPanel.TarefaItem item : fila) {
            modeloFila.addElement(item.formatarResumo());
        }
    }

    private void concluirTarefaAtual() {
        TelaCadastroPanel.TarefaItem feita = fila.desenfileirar();
        if (feita == null) {
            lblFeedback.setText("Não há tarefa ativa para concluir.");
            return;
        }
        tarefas.remover(feita);
        concluidas.empilhar(feita);
        atualizarFoco();
        lblFeedback.setText("Concluída: " + feita.getTitulo());
    }

    private void proximaTarefa() {
        TelaCadastroPanel.TarefaItem atual = fila.desenfileirar();
        if (atual == null) {
            lblFeedback.setText("Nenhuma tarefa disponível na fila.");
            return;
        }
        fila.enfileirar(atual);
        atualizarFoco();
        lblFeedback.setText("Foco alterado para a próxima tarefa.");
    }
}
