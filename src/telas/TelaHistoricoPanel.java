package telas;

import main.components.TelaBaseMenu;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class TelaHistoricoPanel extends TelaBaseMenu {

    public TelaHistoricoPanel(Consumer<String> aoNavegar) {
        super("/image/Principal.png", aoNavegar);

        JLabel tituloHist = new JLabel("HISTÓRICO", SwingConstants.CENTER);
        tituloHist.setFont(new Font("Arial", Font.BOLD, 24));
        tituloHist.setForeground(new Color(82, 107, 84));
        tituloHist.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        areaConteudo.add(tituloHist, BorderLayout.NORTH);
    }
}