
package telas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import modelo.Tarefa;
import pilha.Operacao;
import pilha.Pilha;

public class TelaHistoricoPanel extends JPanel {

    private final Color VERDE = new Color(120, 159, 59);
    private final Color VERDE_ESCURO = new Color(53, 69, 31);
    private final Color FUNDO = new Color(245, 247, 239);
    private final Color VERDE_CLARO = new Color(229, 237, 196);

    private final Pilha historico;
    private final List<Tarefa> tarefas;
    private final Runnable aoAtualizar;

    private JComboBox<String> selecionarTarefa;
    private JComboBox<String> selecionarEstado;
    private JTextArea areaTarefas;
    private JTextArea areaHistorico;

    public TelaHistoricoPanel(
        Pilha historico,
        List<Tarefa> tarefas,
        Runnable aoAtualizar
    ) {
        this.historico = historico;
        this.tarefas = tarefas;
        this.aoAtualizar = aoAtualizar;

        criarInterface();
        atualizarTela();
    }

    public TelaHistoricoPanel(Pilha historico, List<Tarefa> tarefas) {
        this(historico, tarefas, null);
    }

    public TelaHistoricoPanel(Pilha historico) {
        this(historico, criarTarefasExemplo(), null);
    }

    private static List<Tarefa> criarTarefasExemplo() {
        List<Tarefa> exemplos = new ArrayList<>();
        exemplos.add(new Tarefa(1, "Estudar Java"));
        exemplos.add(new Tarefa(2, "Fazer exercícios"));
        exemplos.add(new Tarefa(3, "Revisar estruturas de dados"));
        return exemplos;
    }

    private void criarInterface() {
        setLayout(new BorderLayout(20, 20));
        setBackground(FUNDO);
        setBorder(new EmptyBorder(30, 35, 30, 35));

        JLabel titulo = new JLabel("Histórico de Operações");
        titulo.setFont(new Font("Arial", Font.BOLD, 27));
        titulo.setForeground(VERDE_ESCURO);

        add(titulo, BorderLayout.NORTH);

        JPanel conteudo = new JPanel(new GridLayout(1, 2, 20, 0));
        conteudo.setOpaque(false);

        conteudo.add(criarPainelGerenciar());
        conteudo.add(criarPainelHistorico());

        add(conteudo, BorderLayout.CENTER);
    }

    private JPanel criarPainelGerenciar() {
        JPanel painel = criarCartao();

        JLabel titulo = new JLabel("Gerenciar tarefas");
        titulo.setFont(new Font("Arial", Font.BOLD, 19));
        titulo.setForeground(VERDE_ESCURO);

        selecionarTarefa = new JComboBox<>();
        selecionarEstado = new JComboBox<>(new String[]{
            "Pendente",
            "Em andamento",
            "Concluída",
            "Cancelada"
        });

        estilizarCombo(selecionarTarefa);
        estilizarCombo(selecionarEstado);

        JButton alterar = new JButton("Alterar estado");
        estilizarBotao(alterar);
        alterar.addActionListener(e -> alterarEstado());

        areaTarefas = new JTextArea();
        estilizarArea(areaTarefas);
        areaTarefas.setRows(8);

        JScrollPane rolagem = new JScrollPane(areaTarefas);
        rolagem.setBorder(BorderFactory.createLineBorder(VERDE_CLARO));

        JPanel controles = new JPanel(new GridLayout(3, 1, 10, 10));
        controles.setOpaque(false);
        controles.add(selecionarTarefa);
        controles.add(selecionarEstado);
        controles.add(alterar);

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(controles, BorderLayout.CENTER);
        painel.add(rolagem, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarPainelHistorico() {
        JPanel painel = criarCartao();

        JLabel titulo = new JLabel("Registro de operações");
        titulo.setFont(new Font("Arial", Font.BOLD, 19));
        titulo.setForeground(VERDE_ESCURO);

        areaHistorico = new JTextArea();
        estilizarArea(areaHistorico);

        JScrollPane rolagem = new JScrollPane(areaHistorico);
        rolagem.setBorder(BorderFactory.createLineBorder(VERDE_CLARO));

        JButton desfazer = new JButton("Desfazer última operação");
        estilizarBotao(desfazer);
        desfazer.addActionListener(e -> desfazerOperacao());

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(rolagem, BorderLayout.CENTER);
        painel.add(desfazer, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarCartao() {
        JPanel painel = new JPanel(new BorderLayout(12, 15));
        painel.setBackground(Color.WHITE);
        painel.setBorder(new EmptyBorder(20, 18, 20, 18));
        return painel;
    }

    private void alterarEstado() {
        int indice = selecionarTarefa.getSelectedIndex();

        if (indice < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa.");
            return;
        }

        Tarefa tarefa = tarefas.get(indice);
        int novoEstado = selecionarEstado.getSelectedIndex();

        if (novoEstado == tarefa.getEstado()) {
            JOptionPane.showMessageDialog(
                this,
                "A tarefa já está nesse estado."
            );
            return;
        }

        Operacao operacao = new Operacao(
            tarefa.getCodigoTarefa(),
            tarefa.getEstado()
        );

        if (!historico.push(operacao)) {
            JOptionPane.showMessageDialog(
                this,
                "Não foi possível registrar a operação."
            );
            return;
        }

        tarefa.setEstado(novoEstado);

        atualizarTela();
        notificarAtualizacao();

        JOptionPane.showMessageDialog(
            this,
            "Estado da tarefa atualizado!"
        );
    }

    private void desfazerOperacao() {
        if (historico.estaVazia()) {
            JOptionPane.showMessageDialog(
                this,
                "Não existem operações para desfazer."
            );
            return;
        }

        Operacao operacao = historico.consultarTopo();
        Tarefa encontrada = null;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.getCodigoTarefa() == operacao.getCodigoTarefa()) {
                encontrada = tarefa;
                break;
            }
        }

        if (encontrada == null) {
            JOptionPane.showMessageDialog(
                this,
                "A tarefa dessa operação não foi encontrada."
            );
            return;
        }

        historico.pop();
        encontrada.setEstado(operacao.getEstadoAnterior());

        atualizarTela();
        notificarAtualizacao();

        JOptionPane.showMessageDialog(
            this,
            "Última operação desfeita com sucesso!"
        );
    }

    public void atualizarTela() {
        atualizarTarefas();
        atualizarHistorico();
    }

    private void atualizarTarefas() {
        selecionarTarefa.removeAllItems();
        areaTarefas.setText("");

        for (Tarefa tarefa : tarefas) {
            selecionarTarefa.addItem(
                tarefa.getCodigoTarefa() + " - " + tarefa.getDescricao()
            );

            areaTarefas.append(
                tarefa.getDescricao() +
                "\nEstado: " + nomeEstado(tarefa.getEstado()) +
                "\n\n"
            );
        }

        if (tarefas.isEmpty()) {
            areaTarefas.setText("Nenhuma tarefa cadastrada.");
        }
    }

    private void atualizarHistorico() {
        areaHistorico.setText("");

        for (int i = historico.tamanho() - 1; i >= 0; i--) {
            Operacao operacao = historico.consultar(i);

            areaHistorico.append(
                "Tarefa: " + operacao.getCodigoTarefa() +
                "\nEstado anterior: " +
                nomeEstado(operacao.getEstadoAnterior()) +
                "\n-----------------------------\n\n"
            );
        }

        if (historico.estaVazia()) {
            areaHistorico.setText("Nenhuma operação registrada.");
        }
    }

    private String nomeEstado(int estado) {
        switch (estado) {
            case Operacao.PENDENTE:
                return "Pendente";
            case Operacao.EM_ANDAMENTO:
                return "Em andamento";
            case Operacao.CONCLUIDA:
                return "Concluída";
            case Operacao.CANCELADA:
                return "Cancelada";
            default:
                return "Desconhecido";
        }
    }

    private void estilizarCombo(JComboBox<String> combo) {
        combo.setFont(new Font("Arial", Font.PLAIN, 14));
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(200, 38));
    }

    private void estilizarArea(JTextArea area) {
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setForeground(VERDE_ESCURO);
        area.setBackground(new Color(250, 251, 247));
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(new EmptyBorder(10, 10, 10, 10));
    }

    private void estilizarBotao(JButton botao) {
        botao.setBackground(VERDE);
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setPreferredSize(new Dimension(200, 42));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void notificarAtualizacao() {
        if (aoAtualizar != null) {
            aoAtualizar.run();
        }
    }
}
