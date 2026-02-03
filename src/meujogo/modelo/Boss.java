package meujogo.modelo;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Boss {

    private int x, y;
    private int largura, altura;
    private Image imagem;
    private boolean visivel;
    private int vida;
    private List<Tiro> tiros;
    private int contadorTiro;

    public Boss(int x, int y) {
        this.x = x;
        this.y = y;
        this.visivel = true;
        this.vida = 20;
        this.tiros = new ArrayList<>();
        this.contadorTiro = 0;
        load();
    }

    private void load() {
        ImageIcon ref = new ImageIcon("res//Chefao.gif");
        imagem = ref.getImage();
        largura = imagem.getWidth(null);
        altura = imagem.getHeight(null);
    }

    public void update() {
        contadorTiro++;

        if (contadorTiro % 50 == 0) {
            Tiro t = new Tiro(x, y + altura / 2);
            t.setDx(-4);
            tiros.add(t);
        }

        for (int i = 0; i < tiros.size(); i++) {
            Tiro t = tiros.get(i);
            if (t.isVisible()) t.update();
            else tiros.remove(i--);
        }
    }

    public void perderVida() {
        vida--;
        if (vida <= 0) visivel = false;
    }

   
    public boolean isVisivel() { return visivel; }
    public Image getImagem() { return imagem; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getLargura() { return largura; }
    public int getAltura() { return altura; }
    public List<Tiro> getTiros() { return tiros; }

    public Rectangle getBounds() {
        return new Rectangle(x, y, largura, altura);
    }

    // ================= SETTERS (ESSENCIAIS) =================
    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
