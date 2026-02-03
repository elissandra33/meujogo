package meujogo.modelo;

import javax.swing.*;
import java.awt.*;

public class Tiro {

    private int x, y;
    private int dx;
    private Image imagem;
    private boolean visivel;

    public Tiro(int xInicial, int yInicial) {
        this.x = xInicial;
        this.y = yInicial;
        this.visivel = true;
        this.dx = 5;

        load();
    }

    private void load() {
        ImageIcon ref = new ImageIcon("res//TiroSimples.png");
        imagem = ref.getImage();
    }

    public void update() {
        x += dx;
        if (x > 1024 || x < 0) visivel = false;
    }

    public void setDx(int dx) { this.dx = dx; }

    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isVisible() { return visivel; }
    public void setVisible(boolean visivel) { this.visivel = visivel; }
    public Image getImagem() { return imagem; }
    public Rectangle getBounds() { return new Rectangle(x, y, imagem.getWidth(null), imagem.getHeight(null)); }
}
