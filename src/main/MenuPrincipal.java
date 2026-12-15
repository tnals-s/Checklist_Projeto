
package main;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import modelo.Tarefa;
import pilha.Pilha;
import telas.TelaCadastroPanel;
import telas.TelaHistoricoPanel;

public class MenuPrincipal extends JFrame {

    private final Color VERDE_ESCURO = new Color(53, 69, 31);
    private final Color VERDE = new Color(120, 159, 59);
    private final Color FUNDO = new Color(245, 247, 239);
    private final Color VERDE_CLARO = new Color(229, 237, 196);

    private final List<Tarefa> tarefas = new ArrayList<>();
    private final Pilha historico = new Pilha();

    private CardLayout cardLayout;
    private JPanel painelCentral;
    private JPanel painelLista;

    private JLabel totalLabel;
    private JLabel concluidasLabel;
    private JLabel pendentesLabel;

    private TelaHistoricoPanel telaHistorico;

    public MenuPrincipal() {
        setTitle("Taskflow - Checklist");
        setSize(1080, 650);
        setMinimumSize(new Dimension(900, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        criarMenuLateral();
        criarPainelCentral();

        setVisible(true);
    }

    private void criarMenuLateral() {
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setPreferredSize(new Dimension(220, 600));
        menu.setBackground(VERDE_ESCURO);
        menu.setBorder(new EmptyBorder(30, 18, 25, 18));

        JLabel titulo = new JLabel("TASKFLOW");
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setForeground(Color.WHITE);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(titulo);
        menu.add(Box.createVerticalStrut(45));

        adicionarBotaoMenu(menu, "Início");
        adicionarBotaoMenu(menu, "Cadastro");
        adicionarBotaoMenu(menu, "Histórico");

        menu.add(Box.createVerticalGlue());

        adicionarBotaoMenu(menu, "Sair");

        add(menu, BorderLayout.WEST);
    }

    private void adicionarBotaoMenu(JPanel menu, String texto) {
        JButton botao = new JButton(texto);

        botao.setFont(new Font("Arial", Font.BOLD, 15));
        botao.setForeground(Color.WHITE);
        botao.setBackground(VERDE);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setMaximumSize(new Dimension(185, 45));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);

        botao.addActionListener(e -> executarOpcao(texto));

        menu.add(botao);
        menu.add(Box.createVerticalStrut(14));
    }

    private void criarPainelCentral() {
        cardLayout = new CardLayout();
        painelCentral = new JPanel(cardLayout);
        painelCentral.setBackground(FUNDO);

        painelCentral.add(criarTelaInicio(), "INICIO");

        TelaCadastroPanel cadastro =
            new TelaCadastroPanel(this::executarAcao, tarefas);

        painelCentral.add(cadastro, "CADASTRO");

        telaHistorico = new TelaHistoricoPanel(
            historico,
            tarefas,
            this::atualizarTudo
        );

        painelCentral.add(telaHistorico, "HISTORICO");

        add(painelCentral, BorderLayout.CENTER);
    }

    private JPanel criarTelaInicio() {
        JPanel painel = new JPanel(new BorderLayout(20, 25));
        painel.setBackground(FUNDO);
        painel.setBorder(new EmptyBorder(35, 35, 30, 35));

        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setOpaque(false);

        JLabel titulo = new JLabel("Minhas Tarefas");
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(VERDE_ESCURO);

        JLabel subtitulo = new JLabel(
            "Organize suas atividades de forma simples e eficiente."
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitulo.setForeground(new Color(105, 110, 95));

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 5));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);

        cabecalho.add(textos, BorderLayout.CENTER);
        painel.add(cabecalho, BorderLayout.NORTH);

        JPanel conteudo = new JPanel(new BorderLayout(15, 25));
        conteudo.setOpaque(false);

        JPanel indicadores = new JPanel(new GridLayout(1, 3, 15, 15));
        indicadores.setOpaque(false);

        totalLabel = new JLabel("Total de tarefas: 0");
        concluidasLabel = new JLabel("Concluídas: 0");
        pendentesLabel = new JLabel("Pendentes: 0");

        indicadores.add(criarCartao(totalLabel));
        indicadores.add(criarCartao(concluidasLabel));
        indicadores.add(criarCartao(pendentesLabel));

        conteudo.add(indicadores, BorderLayout.NORTH);

        JPanel painelTarefas = new JPanel(new BorderLayout(10, 15));
        painelTarefas.setBackground(Color.WHITE);
        painelTarefas.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel tituloLista = new JLabel("Lista de Tarefas");
        tituloLista.setFont(new Font("Arial", Font.BOLD, 21));
        tituloLista.setForeground(VERDE_ESCURO);

        painelTarefas.add(tituloLista, BorderLayout.NORTH);

        painelLista = new JPanel();
        painelLista.setLayout(new BoxLayout(painelLista, BoxLayout.Y_AXIS));
        painelLista.setBackground(Color.WHITE);

        JScrollPane rolagem = new JScrollPane(painelLista);
        rolagem.setBorder(null);
        rolagem.getViewport().setBackground(Color.WHITE);

        painelTarefas.add(rolagem, BorderLayout.CENTER);
        conteudo.add(painelTarefas, BorderLayout.CENTER);

        painel.add(conteudo, BorderLayout.CENTER);

        atualizarTudo();

        return painel;
    }

    private JPanel criarCartao(JLabel texto) {
        JPanel cartao = new JPanel(new GridBagLayout());
        cartao.setBackground(Color.WHITE);
        cartao.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(VERDE_CLARO, 2),
            new EmptyBorder(20, 10, 20, 10)
        ));

        texto.setFont(new Font("Arial", Font.BOLD, 16));
        texto.setForeground(VERDE_ESCURO);

        cartao.add(texto);
        return cartao;
    }

    private void atualizarTudo() {
        atualizarIndicadores();
        atualizarLista();
        
        if (telaHistorico != null) {
            telaHistorico.atualizarTela();
        }
    }

    private void atualizarIndicadores() {
        if (totalLabel == null) return;

        int concluidas = 0;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.getEstado() == 2) {
                concluidas++;
            }
        }

        totalLabel.setText("Total de tarefas: " + tarefas.size());
        concluidasLabel.setText("Concluídas: " + concluidas);
        pendentesLabel.setText("Pendentes: " + (tarefas.size() - concluidas));
    }

    private void atualizarLista() {
        if (painelLista == null) return;

        painelLista.removeAll();

        if (tarefas.isEmpty()) {
            JLabel vazio = new JLabel("Nenhuma tarefa cadastrada ainda.");
            vazio.setFont(new Font("Arial", Font.PLAIN, 15));
            vazio.setForeground(Color.GRAY);
            painelLista.add(vazio);
        } else {
            for (Tarefa tarefa : tarefas) {
                JPanel linha = new JPanel(new BorderLayout(10, 5));
                linha.setBackground(Color.WHITE);
                linha.setBorder(new EmptyBorder(12, 8, 12, 8));
                linha.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));

                JLabel descricao = new JLabel(tarefa.getDescricao());
                descricao.setFont(new Font("Arial", Font.BOLD, 15));
                descricao.setForeground(VERDE_ESCURO);

                JLabel estado = new JLabel(nomeEstado(tarefa.getEstado()));
                estado.setFont(new Font("Arial", Font.PLAIN, 13));
                estado.setForeground(VERDE);

                linha.add(descricao, BorderLayout.CENTER);
                linha.add(estado, BorderLayout.EAST);

                painelLista.add(linha);
                painelLista.add(new JSeparator());
            }
        }

        painelLista.revalidate();
        painelLista.repaint();
    }

    private String nomeEstado(int estado) {
        switch (estado) {
            case 0: return "Pendente";
            case 1: return "Em andamento";
            case 2: return "Concluída";
            case 3: return "Cancelada";
            default: return "Desconhecido";
        }
    }

    private void executarOpcao(String opcao) {
        switch (opcao) {
            case "Início":
                atualizarTudo();
                cardLayout.show(painelCentral, "INICIO");
                break;

            case "Cadastro":
                cardLayout.show(painelCentral, "CADASTRO");
                break;

            case "Histórico":
                telaHistorico.atualizarTela();
                cardLayout.show(painelCentral, "HISTORICO");
                break;

            case "Sair":
                int resposta = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja realmente sair do Taskflow?",
                    "Confirmar saída",
                    JOptionPane.YES_NO_OPTION
                );

                if (resposta == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
                break;
        }
    }

    private void executarAcao(String acao) {
        if ("ATUALIZAR".equals(acao)) {
            atualizarTudo();
        } else if ("INICIO".equals(acao)) {
            atualizarTudo();
            cardLayout.show(painelCentral, "INICIO");
        }
    }
}
