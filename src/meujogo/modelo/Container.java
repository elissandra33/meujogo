package meujogo;

import javax.swing.JFrame;
import meujogo.modelo.TelaInicial;

public class Container extends JFrame {

    public Container() {

        setTitle("Meu jogo");
        setSize(1024, 728);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        TelaInicial telaInicial = new TelaInicial(this);
        add(telaInicial);

        setVisible(true);

        telaInicial.requestFocusInWindow();
    }

    public static void main(String[] args) {
        new Container();
    }
}
