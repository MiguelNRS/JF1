import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

public class Menu extends JFrame {
    public Menu() {
        setTitle("Menú");
        setSize(1009, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        ImageIcon imagenFondo = new ImageIcon("./resources/track1.png");
        JLabel labelFondo = new JLabel(imagenFondo);
        labelFondo.setLayout(new BorderLayout());
        SoundPlayer.playSound("./resources/introTheme.wav");
        // Crear el botón "Jugar"
        JButton botonJugar = new JButton("1 Jugador");
        Font font = new Font("Arial", Font.BOLD, 20);
        botonJugar.setFont(font);
        botonJugar.setBackground(Color.GRAY);
        botonJugar.setForeground(Color.WHITE);
        botonJugar.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e) {
                menuTrack menutrack = new menuTrack(1);
                dispose();
            }
        });
        botonJugar.setBounds(213, 216, 264, 132);

        JButton botonJugar2 = new JButton("2 Jugadores");
        botonJugar2.setFont(font);
        botonJugar2.setBackground(Color.GRAY);
        botonJugar2.setForeground(Color.WHITE);
        botonJugar2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                menuTrack menutrack = new menuTrack(2);
                dispose();
            }
        });
        botonJugar2.setBounds(530, 216, 264, 132);

        labelFondo.setLayout(null);

        labelFondo.add(botonJugar);
        labelFondo.add(botonJugar2);


        add(labelFondo);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Menu();
            }
        });
    }
}
