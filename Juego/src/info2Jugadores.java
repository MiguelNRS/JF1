
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class info2Jugadores extends JFrame {
    info2Jugadores(Track track) {
        setTitle("Menú");
        setSize(1009, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        ImageIcon imagenFondo = new ImageIcon("./resources/track1.png");
        JLabel labelFondo = new JLabel(imagenFondo);
        labelFondo.setLayout(new BorderLayout());

        // Crear el área de texto
        JTextArea textoInfo = new JTextArea("  El jugador con el coche rojo lo controlará con las flechas  \n" +
                                            "El jugador con el coche azul lo controlará con las teclas AWSD\n" +
                                            "              Ganará el que antes complete 5 vueltas            ");
        textoInfo.setFont(new Font("Arial", Font.BOLD, 20));
        textoInfo.setEditable(false);
        textoInfo.setBackground(Color.GRAY);
        textoInfo.setOpaque(true);
        textoInfo.setForeground(Color.WHITE);
        textoInfo.setMargin(new Insets(10, 10, 10, 10));

        textoInfo.setBounds(200, 190, 610, 95);


        JButton botonJugar = new JButton("Jugar");
        Font font = new Font("Arial", Font.BOLD, 20);
        botonJugar.setFont(font);
        botonJugar.setBackground(Color.GRAY);
        botonJugar.setForeground(Color.WHITE);
        botonJugar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    App app = new App(track, new Game2(track));
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                dispose();
            }
        });
        botonJugar.setBounds(430, 300, 130, 75);

        labelFondo.setLayout(null);

        labelFondo.add(botonJugar);
        labelFondo.add(textoInfo);
        setContentPane(labelFondo);

        setVisible(true);
    }

    public static void main(String[] args) {
        // Código para iniciar la aplicación con un Track dummy
        // Track track = new Track(); // Asegúrate de tener una clase Track definida
        // new info2Jugadores(track);
    }
}
