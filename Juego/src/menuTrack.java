
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

public class menuTrack extends JFrame {
    final public static int HEIGHT = 550;
    final public static int WIDTH = 1009;
    public menuTrack(int numjug) {
        setTitle("Seleccion de pista");
        setSize(WIDTH, HEIGHT);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Crear panel para los botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 2));

        // Crear botones con imágenes
        ImageIcon imagen1 = new ImageIcon("./resources/track1.png");
        ImageIcon imagen1Scaled = ImageScaler.scaleImageIcon(imagen1, WIDTH/2, HEIGHT/2);
        JButton boton1 = new JButton(imagen1Scaled);
        boton1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Track track=new Track1();
                    if (numjug==1) {
                        App app = new App(track, new Game1(track));
                    }
                    else if (numjug==2){
                        info2Jugadores Info2Jugadores = new info2Jugadores(track);
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                dispose();
            }
        });

        ImageIcon imagen2 = new ImageIcon("./resources/track2.png");
        ImageIcon imagen2Scaled = ImageScaler.scaleImageIcon(imagen2, WIDTH/2, HEIGHT/2);
        JButton boton2 = new JButton(imagen2Scaled);
        boton2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Track track=new Track2();
                    if (numjug==1) {
                        App app = new App(track, new Game1(track));
                    }
                    else if (numjug==2){
                        info2Jugadores Info2Jugadores = new info2Jugadores(track);
                    }                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                dispose();
            }
        });

        ImageIcon imagen3 = new ImageIcon("./resources/track3.png");
        ImageIcon imagen3Scaled = ImageScaler.scaleImageIcon(imagen3, WIDTH/2, HEIGHT/2);
        JButton boton3 = new JButton(imagen3Scaled);
        boton3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Track track=new Track3();
                    if (numjug==1) {
                        App app = new App(track, new Game1(track));
                    }
                    else if (numjug==2){
                        info2Jugadores Info2Jugadores = new info2Jugadores(track);
                    }                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                dispose();
            }
        });

        ImageIcon imagen4 = new ImageIcon("./resources/track4.png");
        ImageIcon imagen4Scaled = ImageScaler.scaleImageIcon(imagen4, WIDTH/2, HEIGHT/2);
        JButton boton4 = new JButton(imagen4Scaled);
        boton4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Track track=new Track4();
                    if (numjug==1) {
                        App app = new App(track, new Game1(track));
                    }
                    else if (numjug==2){
                        info2Jugadores Info2Jugadores = new info2Jugadores(track);
                    }                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                dispose();
            }
        });
        panelBotones.add(boton1);
        panelBotones.add(boton2);
        panelBotones.add(boton3);
        panelBotones.add(boton4);
        add(panelBotones);
        setVisible(true);
    }


}
