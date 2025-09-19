import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;


public class Background extends JPanel implements Runnable{

    final public static int HEIGHT = 550;
    final public static int WIDTH = 1009;

    Game game;
    JButton botonSalir;
    static boolean partidaTerminada;

    Collection<Integer> keysPressed;

    Background(Track track,Game game) throws IOException {
        super();
        this.game=game;
        keysPressed = new HashSet<>();
        botonSalir = new JButton("Salir");
        Font font = new Font("Arial", Font.BOLD, 20);
        botonSalir.setFont(font);
        botonSalir.setBackground(Color.GRAY);
        botonSalir.setForeground(Color.WHITE);
        this.add(botonSalir);

        this.setPreferredSize(new Dimension(WIDTH,HEIGHT));

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                keysPressed.add(e.getKeyCode());
            }
            @Override
            public void keyReleased(KeyEvent e) {
                keysPressed.remove(e.getKeyCode());
            }
        });

        Thread t = new Thread(this);

        t.start();

    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponents(g);
        game.paint(g);
        botonSalir.repaint();
    }

    @Override
    public void run() {
        while (game.partidaTerminada()){
            if (game.countdown!=0) {
                for (int i = 0; i <= 3; i++) {
                    game.countdown = 3 - i;
                    this.repaint();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                }
            }
            else {;
                game.recalculatePositions(keysPressed);
                game.laps();
                game.partidaIniciada=true;
                this.repaint();
                try {
                    Thread.sleep(1000 / game.FPS);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}