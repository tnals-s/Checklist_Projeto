
package telas;

import main.components.TelaBaseMenu;
import modelo.Tarefa;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class TelaCadastroPanel extends TelaBaseMenu {

    private final Color VERDE = new Color(120, 159, 59);
    private final Color VERDE_ESCURO = new Color(53, 69, 31);
    private final Color FUNDO = new Color(245, 247, 239);

    private final List<Tarefa> tarefas;
    private JTextField campoDescricao;

    public TelaCadastroPanel(
        Consumer<String> aoNavegar,
        List<Tarefa> tarefas
    ) {
        super(aoNavegar);
        this.tarefas = tarefas;

        criarInterface();
    }

    private void criarInterface() {
        setLayout(new BorderLayout());
        setBackground(FUNDO);
        setBorder(new EmptyBorder(40, 45, 40, 45));

        JLabel titulo = new JLabel("Cadastrar nova tarefa");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(VERDE_ESCURO);

        JLabel subtitulo = new JLabel(
            "Adicione uma atividade à sua lista."
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitulo.setForeground(Color.GRAY);

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 8));
        cabecalho.setOpaque(false);
        cabecalho.add(titulo);
        cabecalho.add(subtitulo);

        add(cabecalho, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(new EmptyBorder(30, 30, 30, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);

        JLabel legenda = new JLabel("Descrição da tarefa");
        legenda.setFont(new Font("Arial", Font.BOLD, 15));
        legenda.setForeground(VERDE_ESCURO);
        formulario.add(legenda, gbc);

        gbc.gridy++;

        campoDescricao = new JTextField();
        campoDescricao.setFont(new Font("Arial", Font.PLAIN, 16));
        campoDescricao.setPreferredSize(new Dimension(400, 45));
        campoDescricao.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 215, 200)),
            new EmptyBorder(8, 10, 8, 10)
        ));

        formulario.add(campoDescricao, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(20, 0, 8, 0);

        JButton cadastrar = new JButton("Cadastrar tarefa");
        estilizarBotao(cadastrar);
        cadastrar.addActionListener(e -> cadastrarTarefa());

        formulario.add(cadastrar, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(8, 0, 8, 0);

        JButton voltar = new JButton("Voltar ao início");
        voltar.setFont(new Font("Arial", Font.PLAIN, 14));
        voltar.setForeground(VERDE_ESCURO);
        voltar.setBackground(Color.WHITE);
        voltar.setFocusPainted(false);
        voltar.setBorderPainted(false);
        voltar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        voltar.addActionListener(e -> {
            if (aoNavegar != null) {
                aoNavegar.accept("INICIO");
            }
        });

        formulario.add(voltar, gbc);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.add(formulario);

        add(centro, BorderLayout.CENTER);
    }

    private void cadastrarTarefa() {
        String descricao = campoDescricao.getText().trim();

        if (descricao.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Digite a descrição da tarefa."
            );
            campoDescricao.requestFocus();
            return;
        }

        int codigo = 1;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.getCodigoTarefa() >= codigo) {
                codigo = tarefa.getCodigoTarefa() + 1;
            }
        }

        tarefas.add(new Tarefa(codigo, descricao));

        JOptionPane.showMessageDialog(
            this,
            "Tarefa cadastrada com sucesso!"
        );

        campoDescricao.setText("");
        campoDescricao.requestFocus();

        if (aoNavegar != null) {
            aoNavegar.accept("ATUALIZAR");
        }
    }

    private void estilizarBotao(JButton botao) {
        botao.setBackground(VERDE);
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Arial", Font.BOLD, 15));
        botao.setPreferredSize(new Dimension(400, 45));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
