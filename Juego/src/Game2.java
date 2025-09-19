import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Collection;

public class Game2 extends Game{
    Track track;
    Coche coche1;
    Coche coche2;
    public Game2(Track track) {
        try {
            this.track=track;
            coche1 = new Coche(track.obtainCheckpoints()[track.obtainCheckpoints().length-1][0]-40,track.obtainCheckpoints()[track.obtainCheckpoints().length-1][1],acceleration,maxSpeed,handling,angle,"./resources/coche.png");
            coche2 = new Coche(track.obtainCheckpoints()[track.obtainCheckpoints().length-1][0],track.obtainCheckpoints()[track.obtainCheckpoints().length-1][1],acceleration,maxSpeed,handling,angle,"./resources/coche2.png");

        } catch (IOException e) {
            e.printStackTrace();
            System.exit(-5);
        }
    }
    @Override

    public void paint(Graphics g) {
        track.paint(g);
        coche1.paint(g);
        coche2.paint(g);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Laps: "+coche1.laps+"/"+vueltas,870,30);//vueltas coche1
        g.drawString("Laps: "+coche2.laps+"/"+vueltas,0,30);//vueltas coche2
        if (partidaTerminada()==false) {
            if (coche1.laps==5){
                g.setFont(new Font("Arial", Font.BOLD, 40));
                g.drawString("Ha ganado el jugador rojo", 350, 210);
            }
            else if (coche2.laps==5){
                g.setFont(new Font("Arial", Font.BOLD, 40));
                g.drawString("Ha ganado el jugador azul", 350, 210);
            }
        }
        if (countdown!=0){
            g.setFont(new Font("Arial", Font.BOLD, 100));
            g.drawString(String.valueOf(countdown), 470, 300);
        }

    }
    @Override
    public void recalculatePositions(Collection<Integer> keysPressed) {
        if(keysPressed.contains(KeyEvent.VK_UP))
            coche1.speeding(true);
        else if(keysPressed.contains(KeyEvent.VK_DOWN))
            coche1.speeding(false);
        if(keysPressed.contains(KeyEvent.VK_RIGHT))
            coche1.turn(true);
        else if (keysPressed.contains(KeyEvent.VK_LEFT))
            coche1.turn(false);
        coche1.move();

        if(keysPressed.contains(KeyEvent.VK_W))
            coche2.speeding(true);
        else if(keysPressed.contains(KeyEvent.VK_S))
            coche2.speeding(false);
        if(keysPressed.contains(KeyEvent.VK_D))
            coche2.turn(true);
        else if (keysPressed.contains(KeyEvent.VK_A))
            coche2.turn(false);
        coche2.move();
    }
    @Override
    public void laps(){
        int[][]checkPoints=track.obtainCheckpoints();
        int xpos = checkPoints[coche1.checkpointsTaken][0];
        int ypos = checkPoints[coche1.checkpointsTaken][1];
        if ((coche1.x-coche1.icon.getWidth()*2 <= xpos) && ((coche1.x + coche1.icon.getWidth()*2) >= xpos) && (coche1.y-coche1.icon.getHeight() <= ypos) && (coche1.y + coche1.icon.getHeight()*2 >= ypos)){
            coche1.checkpointsTaken += 1;
        }
        if (coche1.checkpointsTaken==checkPoints.length){
            coche1.laps+=1;
            coche1.checkpointsTaken=0;
        }
        xpos = checkPoints[coche2.checkpointsTaken][0];
        ypos = checkPoints[coche2.checkpointsTaken][1];
        if ((coche2.x-coche1.icon.getWidth()*2 <= xpos) && ((coche2.x + coche1.icon.getWidth()*2) >= xpos) && (coche2.y-coche1.icon.getHeight() <= ypos) && (coche2.y + coche1.icon.getHeight()*2 >= ypos)){
            coche2.checkpointsTaken += 1;
        }
        if (coche2.checkpointsTaken==checkPoints.length){
            coche2.laps+=1;
            coche2.checkpointsTaken=0;
        }
    }
    @Override
    public boolean partidaTerminada(){
        if (coche1.laps==5 || coche2.laps==5){
            return false;
        }
        else{
            return true;
        }
    }
}
