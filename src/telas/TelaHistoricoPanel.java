package telas;

import main.components.TelaBaseMenu;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class TelaHistoricoPanel extends TelaBaseMenu {

    private final Estruturas.Pilha<TelaCadastroPanel.TarefaItem> concluidas;
    private final DefaultListModel<String> modelo = new DefaultListModel<>();

    public TelaHistoricoPanel(Consumer<String> aoNavegar, Estruturas.Lista<TelaCadastroPanel.TarefaItem> tarefas,
                              Estruturas.Fila<TelaCadastroPanel.TarefaItem> fila, Estruturas.Pilha<TelaCadastroPanel.TarefaItem> concluidas) {
        super("/image/Principal.png", aoNavegar);

        JLabel tituloHist = new JLabel("HISTÓRICO", SwingConstants.CENTER);
        tituloHist.setFont(new Font("Arial", Font.BOLD, 24));
        tituloHist.setForeground(new Color(82, 107, 84));
        tituloHist.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        areaConteudo.add(tituloHist, BorderLayout.NORTH);
        areaConteudo.add(new JScrollPane(new JList<>(modelo)), BorderLayout.CENTER);
        areaConteudo.setBorder(BorderFactory.createEmptyBorder(0, 36, 32, 36));
        this.concluidas = concluidas;

        JButton btnDesfazer = new JButton("Desfazer última conclusão");
        btnDesfazer.setBackground(new Color(82, 107, 84));
        btnDesfazer.setForeground(Color.WHITE);
        areaConteudo.add(btnDesfazer, BorderLayout.SOUTH);

        btnDesfazer.addActionListener(e -> {
            TelaCadastroPanel.TarefaItem volta = concluidas.desempilhar();
            if (volta != null) {
                tarefas.adicionar(volta);
                fila.enfileirar(volta);
                atualizarHistorico();
            }
        });
    }

    public void atualizarHistorico() {
        modelo.clear();
        for (TelaCadastroPanel.TarefaItem item : concluidas) {
            modelo.addElement(item.formatarResumo());
        }
    }
}