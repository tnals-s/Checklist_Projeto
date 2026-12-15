package main.components;
import javax.swing.JPanel;
import java.util.function.Consumer;

public class TelaBaseMenu extends JPanel {

    protected Consumer<String> aoNavegar;

    public TelaBaseMenu(Consumer<String> aoNavegar) {
        this.aoNavegar = aoNavegar;
    }
}
