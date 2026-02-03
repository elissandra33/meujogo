package meujogo.modelo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class Player {

    private int x, y;
    private int dx, dy;
    private Image imagem;
    private int largura, altura;
    private List<Tiro> tiros;
    private boolean isVisible;
    private int vida;

    public Player() {
        x = 100;
        y = 300;
        isVisible = true;
        vida = 3;
        tiros = new ArrayList<>();
    }

    public void load() {
        ImageIcon ref = new ImageIcon("res/spaceship2.png");
        imagem = ref.getImage();
        largura = imagem.getWidth(null);
        altura = imagem.getHeight(null);
    }

    public void update() {
        x += dx;
        y += dy;

        if (x < 0) x = 0;
        if (x > 1024 - largura) x = 1024 - largura;
        if (y < 0) y = 0;
        if (y > 768 - altura) y = 768 - altura;
    }

    public void tiroSimples() {
        tiros.add(new Tiro(x + largura, y + altura / 2));
    }

    public void perderVida() {
        if (vida > 0) vida--;
        if (vida == 0) isVisible = false;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public int getVida() { return vida; }
    public boolean isVisible() { return isVisible; }
    public Image getImagem() { return imagem; }
    public int getX() { return x; }
    public int getY() { return y; }
    public List<Tiro> getTiros() { return tiros; }
    public Rectangle getBounds() { return new Rectangle(x, y, largura, altura); }

    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_A) tiroSimples();
        if (tecla == KeyEvent.VK_UP) dy = -5;
        if (tecla == KeyEvent.VK_DOWN) dy = 5;
        if (tecla == KeyEvent.VK_LEFT) dx = -5;
        if (tecla == KeyEvent.VK_RIGHT) dx = 5;
    }

    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_DOWN) dy = 0;
        if (tecla == KeyEvent.VK_LEFT || tecla == KeyEvent.VK_RIGHT) dx = 0;
    }

    public int getLargura() { return largura; }
    public int getAltura() { return altura; }
}
