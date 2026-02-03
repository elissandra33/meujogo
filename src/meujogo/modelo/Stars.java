package meujogo.modelo;

import java.awt.*;

public class Stars {

    private int x, y;
    private int velocidade = 1;

    public Stars(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        x -= velocidade;
        if (x < 0) x = 1024;
    }

    public void draw(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(x, y, 2, 2);
    }
}
