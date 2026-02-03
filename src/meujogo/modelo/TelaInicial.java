package meujogo.modelo;

import javax.swing.*;
import javax.sound.sampled.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class TelaInicial extends JPanel {

    private JFrame janela;
    private List<Point> estrelas;

    private Rectangle botaoIniciar;
    private Rectangle botaoInfo;

    private boolean mostrarInfo = false;

    private Clip musicaMenu;

    private static final String NOME_JOGO = "JOGO DE NAVE";

    public TelaInicial(JFrame janela) {
        this.janela = janela;

        setFocusable(true);
        setDoubleBuffered(true);
        setBackground(Color.BLACK);


        estrelas = new ArrayList<>();
        for (int i = 0; i < 120; i++) {
            estrelas.add(new Point(
                    (int) (Math.random() * 1024),
                    (int) (Math.random() * 728)
            ));
        }


        botaoInfo = new Rectangle(20, 20, 170, 40);
        botaoIniciar = new Rectangle(412, 360, 200, 60);

        tocarMusica();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                if (botaoInfo.contains(e.getPoint())) {
                    mostrarInfo = !mostrarInfo;
                    repaint();
                }

                if (botaoIniciar.contains(e.getPoint())) {
                    iniciarJogo();
                }
            }
        });
    }



    private void tocarMusica() {
        try {
            File arquivo = new File("res//musica (2).wav");
            AudioInputStream audio = AudioSystem.getAudioInputStream(arquivo);
            musicaMenu = AudioSystem.getClip();
            musicaMenu.open(audio);
            musicaMenu.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            System.out.println("Erro ao tocar música");
            e.printStackTrace();
        }
    }

    private void pararMusica() {
        if (musicaMenu != null) {
            musicaMenu.stop();
            musicaMenu.close();
        }
    }


    private void iniciarJogo() {
        pararMusica();
        janela.getContentPane().removeAll();
        janela.add(new Fase());
        janela.revalidate();
        janela.repaint();
    }



    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;


        g2d.setColor(new Color(80, 120, 200));
        for (Point p : estrelas) {
            g2d.fillRect(p.x, p.y, 1, 1);
        }


        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 56));
        g2d.drawString(NOME_JOGO, 300, 140);


        g2d.setColor(new Color(30, 30, 30));
        g2d.fill(botaoInfo);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        g2d.drawString("INFORMAÇÕES", 35, 47);


        if (mostrarInfo) {
            g2d.setColor(new Color(15, 15, 15, 230));
            g2d.fillRoundRect(20, 70, 260, 140, 12, 12);

            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            g2d.drawString("COMANDOS", 40, 100);

            g2d.setFont(new Font("Arial", Font.PLAIN, 15));
            g2d.drawString("↑ ↓ ← →  MOVER", 40, 130);
            g2d.drawString("A  ATIRAR", 40, 155);
            g2d.drawString("3 VIDAS", 40, 180);
        }


        g2d.setColor(new Color(40, 40, 40));
        g2d.fill(botaoIniciar);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 26));
        g2d.drawString("INICIAR", 455, 400);


        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString("ESC  SAIR", 920, 30);
    }
}
