import java.awt.*;
import java.util.Collection;

public abstract class Game {
    int countdown = 3;
    boolean partidaIniciada;
    public static final int FPS = 30;
    public static final double acceleration = 1;
    public static final int maxSpeed = 7;
    public static final int handling = 6;
    public static final int angle = 270;
    public static final int vueltas = 5;

    Game(){
    }

    public void recalculatePositions(Collection<Integer> keysPressed) {
    }

    public void laps() {
    }


    public void paint(Graphics g) {
    }

    public boolean partidaTerminada() {
        return true;
    }
}
