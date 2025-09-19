import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Collection;

public abstract class Track {
    Image fondo;
    int checkPointsTaken;
    boolean lapCompleted;
    int lapCounter;
    Track() throws IOException {
        checkPointsTaken=0;
        this.lapCompleted=false;
        this.lapCounter=0;
    }

    Image readIconImage(String path) throws IOException {
        return ImageIO.read(new File(path));
    }

    void paint(Graphics g){
        g.drawImage(fondo,0,0,null);
    }

    public abstract int[][] obtainCheckpoints();
}