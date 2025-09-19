
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class App extends JFrame {
    Background fondo;
    JButton botonSalir;
    App(Track track, Game game) throws IOException {
        super("Juego");
        fondo = new Background(track,game);
        botonSalir = new JButton("Salir");
        Font font = new Font("Arial", Font.BOLD, 20);
        botonSalir.setFont(font);
        botonSalir.setBackground(Color.GRAY);
        botonSalir.setForeground(Color.WHITE);
        botonSalir.setBounds(465, 6, 78, 34);
        botonSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Menu menu = new Menu();
                dispose();
            }
        });
        SoundPlayer.stopSound();
        this.add(botonSalir);
        this.add(fondo);
        this.setResizable(false);
        this.setVisible(true);
        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        fondo.requestFocus();
        fondo.repaint();
        botonSalir.repaint();
        setLocationRelativeTo(null);
    }
}