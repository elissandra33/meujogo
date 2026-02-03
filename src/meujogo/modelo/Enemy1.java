package meujogo.modelo;

import javax.swing.*;
import java.awt.*;

public class Enemy1 {

    private int x, y;
    private int largura, altura;
    private Image imagem;
    private boolean visivel;
    private int velocidade = 2;

    public Enemy1(int x, int y) {
        this.x = x;
        this.y = y;
        visivel = true;
    }

    public void load() {
        ImageIcon ref = new ImageIcon("res/enemy1.png");
        imagem = ref.getImage();
        largura = imagem.getWidth(null);
        altura = imagem.getHeight(null);
    }

    public void update() {
        x -= velocidade;
        if (x < -largura) visivel = false;
    }

    public boolean isVisivel() { return visivel; }
    public void setVisivel(boolean visivel) { this.visivel = visivel; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getLargura() { return largura; }
    public int getAltura() { return altura; }
    public Image getImagem() { return imagem; }
    public Rectangle getBounds() { return new Rectangle(x, y, largura, altura); }
}
