import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.Collection;

public class Game1 extends Game {
    Track track;
    Coche coche;
    Cronometro crono;
    double[] tiempos;
    
    public Game1(Track track){
        try {
            this.track=track;
            coche = new Coche(track.obtainCheckpoints()[track.obtainCheckpoints().length-1][0],track.obtainCheckpoints()[track.obtainCheckpoints().length-1][1],acceleration,maxSpeed,handling,angle,"./resources/coche.png");
            crono=new Cronometro();
            tiempos= new double[vueltas];
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(-5);
        }
    }
    @Override

    public void paint(Graphics g) {
        track.paint(g);
        coche.paint(g);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Laps: "+track.lapCounter+"/"+vueltas,870,30);
        g.drawString("Current time: "+(String.format("%.3f", crono.obtainTime())),600,30);
        for (int i = 0; i < tiempos.length; i++) {
            if (tiempos[i] == 0) {
                break;
            }
            g.drawString(String.format("%.3f", tiempos[i]),0,30+30*i);
        }
        if (partidaTerminada()==false) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Partida terminada", 350, 210);
        }
        if (countdown!=0){
            g.setFont(new Font("Arial", Font.BOLD, 100));
            g.drawString(String.valueOf(countdown), 470, 300);
        }
    }
    @Override
    public void recalculatePositions(Collection<Integer> keysPressed) {
        if (partidaIniciada==false){
            crono.start();
        }
        if(keysPressed.contains(KeyEvent.VK_UP))
            coche.speeding(true);
        else if(keysPressed.contains(KeyEvent.VK_DOWN))
            coche.speeding(false);
        if(keysPressed.contains(KeyEvent.VK_RIGHT))
            coche.turn(true);
        else if (keysPressed.contains(KeyEvent.VK_LEFT))
            coche.turn(false);

        coche.move();
    }
    @Override
    public void laps(){
        int[][]checkPoints=track.obtainCheckpoints();
        int xpos = checkPoints[track.checkPointsTaken][0];
        int ypos = checkPoints[track.checkPointsTaken][1];
        if ((coche.x-coche.icon.getWidth()*2 <= xpos) && ((coche.x + coche.icon.getWidth()*2) >= xpos) && (coche.y-coche.icon.getHeight() <= ypos) && (coche.y + coche.icon.getHeight()*2 >= ypos)){
            track.checkPointsTaken += 1;
        }
        if (track.checkPointsTaken==checkPoints.length){
            tiempos[track.lapCounter]= crono.obtainTime();
            track.lapCounter+=1;
            track.checkPointsTaken=0;
            crono.start();
        }
    }
    @Override
    public boolean partidaTerminada(){
        if (tiempos[vueltas-1]!=0){
            return false;
        }
        else{
            return true;
        }
    }
}