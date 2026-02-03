package meujogo.modelo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.sound.sampled.*;
import java.io.File;

public class Fase extends JPanel implements ActionListener {

    private Player player;
    private Timer timer;
    private List<Enemy1> inimigos;
    private List<Stars> stars;

    private Boss boss;
    private boolean bossAtivo;

    private boolean venceu;
    private boolean gameOver;

    private Image fundo;
    private Image vida;

    private Clip musica;

    private static final int TOTAL_INIMIGOS = 10;
    private int bossDirecao = 2;

    public Fase() {

        setFocusable(true);
        setDoubleBuffered(true);

        fundo = new ImageIcon("res/Background.png").getImage();
        vida = new ImageIcon("res/vida.png").getImage();

        player = new Player();
        player.load();

        inimigos = new ArrayList<>();
        for (int i = 0; i < TOTAL_INIMIGOS; i++) {
            Enemy1 in = new Enemy1(900 + i * 100, 80 + (i % 5) * 90);
            in.load();
            inimigos.add(in);
        }

        stars = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            stars.add(new Stars(
                    (int) (Math.random() * 1024),
                    (int) (Math.random() * 728)
            ));
        }

        boss = new Boss(800, 200);
        bossAtivo = false;
        venceu = false;
        gameOver = false;

        tocarMusica();

        addKeyListener(new TecladoAdapter());

        timer = new Timer(16, this);
        timer.start();

        SwingUtilities.invokeLater(this::requestFocusInWindow);
    }


    private void tocarMusica() {
        try {
            File arquivo = new File("res/musicaa.wav");

            AudioInputStream audio =
                    AudioSystem.getAudioInputStream(arquivo);

            musica = AudioSystem.getClip();
            musica.open(audio);
            musica.start();
            musica.loop(Clip.LOOP_CONTINUOUSLY);

            System.out.println("Música tocando!");

        } catch (Exception e) {
            System.out.println("Erro ao tocar música");
            e.printStackTrace();
        }
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.drawImage(fundo, 0, 0, this);

        for (Stars s : stars) s.draw(g2d);

        if (player.isVisible()) {
            g2d.drawImage(player.getImagem(), player.getX(), player.getY(), this);
        }

        for (Tiro t : player.getTiros()) {
            if (t.isVisible()) {
                g2d.drawImage(t.getImagem(), t.getX(), t.getY(), this);
            }
        }

        for (Enemy1 in : inimigos) {
            if (in.isVisivel()) {
                g2d.drawImage(in.getImagem(), in.getX(), in.getY(), this);
            }
        }

        if (bossAtivo && boss.isVisivel()) {
            g2d.drawImage(
                    boss.getImagem(),
                    boss.getX(),
                    boss.getY(),
                    boss.getLargura(),
                    boss.getAltura(),
                    this
            );

            for (Tiro t : boss.getTiros()) {
                if (t.isVisible()) {
                    g2d.drawImage(t.getImagem(), t.getX(), t.getY(), this);
                }
            }
        }


        int tam = 30;
        for (int i = 0; i < player.getVida(); i++) {
            g2d.drawImage(vida, 10 + i * (tam + 5), 10, tam, tam, this);
        }


        if (gameOver && !venceu) {
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Arial", Font.BOLD, 50));
            g2d.drawString("GAME OVER", 360, 350);
        }


        if (venceu) {
            g2d.setColor(Color.GREEN);
            g2d.setFont(new Font("Arial", Font.BOLD, 50));
            g2d.drawString("FIM DE JOGO", 330, 350);
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if (gameOver) return;

        if (player.isVisible()) {
            player.update();
        }

        for (int i = 0; i < player.getTiros().size(); i++) {
            Tiro t = player.getTiros().get(i);
            if (t.isVisible()) t.update();
            else player.getTiros().remove(i--);
        }

        for (Enemy1 in : inimigos) in.update();
        inimigos.removeIf(in -> !in.isVisivel());

        if (!bossAtivo && inimigos.isEmpty()) {
            bossAtivo = true;
        }

        if (bossAtivo && boss.isVisivel()) {
            boss.update();
            moverBoss();
        }

        checarColisoes();
        repaint();
    }


    private void moverBoss() {
        boss.setY(boss.getY() + bossDirecao);

        if (boss.getY() <= 20 || boss.getY() >= 500) {
            bossDirecao *= -1;
        }
    }


    private void checarColisoes() {

        Rectangle nave = player.getBounds();

        if (!player.isVisible()) {
            gameOver = true;
            timer.stop();
            return;
        }

        for (Enemy1 in : inimigos) {
            if (in.isVisivel() && nave.intersects(in.getBounds())) {
                player.perderVida();
                in.setVisivel(false);
            }
        }

        for (Tiro t : player.getTiros()) {
            if (!t.isVisible()) continue;

            Rectangle r = t.getBounds();

            for (Enemy1 in : inimigos) {
                if (in.isVisivel() && r.intersects(in.getBounds())) {
                    in.setVisivel(false);
                    t.setVisible(false);
                }
            }

            if (bossAtivo && boss.isVisivel() && r.intersects(boss.getBounds())) {
                boss.perderVida();
                t.setVisible(false);

                if (!boss.isVisivel()) {
                    venceu = true;
                    gameOver = true;
                    timer.stop();
                }
            }
        }

        if (bossAtivo && boss.isVisivel()) {
            for (Tiro t : boss.getTiros()) {
                if (t.isVisible() && nave.intersects(t.getBounds())) {
                    player.perderVida();
                    t.setVisible(false);
                }
            }
        }
    }


    private class TecladoAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            player.keyPressed(e);
        }

        @Override
        public void keyReleased(KeyEvent e) {
            player.keyReleased(e);
        }
    }
}
