package main.components;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class MenuLateralPanel extends JPanel {

    public static final Color COR_BOTAO_PRINCIPAL = new Color(82, 107, 84);
    public static final Color COR_BOTAO_SAIR = new Color(176, 202, 162);

    public MenuLateralPanel(Consumer<String> aoNavegar) {
        setOpaque(false);
        setPreferredSize(new Dimension(375, 800));
        setLayout(new BorderLayout());

        // Painel normal dos botões (respeitando sua borda superior de 155px)
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new BoxLayout(painelBotoes, BoxLayout.Y_AXIS));
        painelBotoes.setOpaque(false);
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(155, 20, 36, 20));

        BotaoArredondado btnCadastro = new BotaoArredondado("Cadastro", COR_BOTAO_PRINCIPAL, Color.WHITE);
        BotaoArredondado btnFocoDia = new BotaoArredondado("Foco do Dia", COR_BOTAO_PRINCIPAL, Color.WHITE);
        BotaoArredondado btnHistorico = new BotaoArredondado("Histórico", COR_BOTAO_PRINCIPAL, Color.WHITE);
        BotaoArredondado btnSair = new BotaoArredondado("Sair", COR_BOTAO_SAIR, Color.WHITE);

        painelBotoes.add(btnCadastro);
        painelBotoes.add(Box.createRigidArea(new Dimension(0, 14)));
        painelBotoes.add(btnFocoDia);
        painelBotoes.add(Box.createRigidArea(new Dimension(0, 14)));
        painelBotoes.add(btnHistorico);
        painelBotoes.add(Box.createVerticalGlue());
        painelBotoes.add(btnSair);

        btnCadastro.addActionListener(e -> aoNavegar.accept("Cadastro"));
        btnFocoDia.addActionListener(e -> aoNavegar.accept("Foco"));
        btnHistorico.addActionListener(e -> aoNavegar.accept("Historico"));
        btnSair.addActionListener(e -> aoNavegar.accept("Inicio"));

        // Camada superior com layout absoluto para o botão invisível sobre a logo TASKFLOW
        JPanel camadaLogo = new JPanel(null);
        camadaLogo.setOpaque(false);

        JButton btnLogoTaskflow = new JButton();
        btnLogoTaskflow.setOpaque(false);
        btnLogoTaskflow.setContentAreaFilled(false);
        btnLogoTaskflow.setBorderPainted(false);
        btnLogoTaskflow.setFocusPainted(false);
        btnLogoTaskflow.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogoTaskflow.setToolTipText("Voltar para Tarefas");
        btnLogoTaskflow.setBounds(55, 45, 300, 85);
        btnLogoTaskflow.addActionListener(e -> aoNavegar.accept("Ordenacao"));

        camadaLogo.add(btnLogoTaskflow);

        // JLayeredPane sobrepõe camadaLogo acima de painelBotoes sem bloquear os cliques abaixo
        JLayeredPane camadas = new JLayeredPane();
        camadas.setLayout(new OverlayLayout(camadas));
        camadaLogo.setAlignmentX(0f);
        camadaLogo.setAlignmentY(0f);
        painelBotoes.setAlignmentX(0f);
        painelBotoes.setAlignmentY(0f);

        camadas.add(camadaLogo, JLayeredPane.PALETTE_LAYER);
        camadas.add(painelBotoes, JLayeredPane.DEFAULT_LAYER);

        add(camadas, BorderLayout.CENTER);
    }
}