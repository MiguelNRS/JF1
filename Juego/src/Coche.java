import javax.imageio.ImageIO;
import java.util.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
public class Coche {
    int x;
    int y;
    double Xspeed;
    double Yspeed;
    double maxSpeed;
    double acceleration;
    double breaking;
    int angle;
    double handling;
    BufferedImage  icon;
    int laps;
    int checkpointsTaken;
    public Coche(int x, int y, double acceleration,int maxSpeed,double handling,int angle,String icon) throws IOException {
        this.x = x;
        this.y = y;
        this.Xspeed = 0;
        this.Yspeed=0;
        this.acceleration=acceleration;
        this.breaking=acceleration*2;
        this.maxSpeed=maxSpeed;
        this.angle=angle;
        this.handling=handling;
        this.icon=readIconImage(icon);
        this.laps=0;
        this.checkpointsTaken=0;
    }

    private BufferedImage readIconImage(String path) throws IOException {
        return ImageIO.read(new File(path));
    }

    void move(){
        this.x = (int) (Xspeed+x);
        this.y = (int) (Yspeed+y);
        if (x < 0) {
            x = 0;
            Xspeed = 0;
            Yspeed = 0;
        } else if (x + icon.getWidth() > Background.WIDTH) {
            x = Background.WIDTH - icon.getWidth();
            Xspeed = 0;
            Yspeed = 0;
        }
        if (y < 0) {
            y = 0;
            Yspeed = 0;
            Xspeed = 0;
        } else if (y +  icon.getHeight() > Background.HEIGHT) {
            y = Background.HEIGHT -  icon.getHeight();
            Xspeed = 0;
            Yspeed = 0;
        }
    }

    void turn(boolean direction){//True es derecha false izquierda
        if (direction==true) {
            this.angle += handling;
        }
        else{
            this.angle -= handling;
        }
        double abs=Math.sqrt(this.Xspeed * this.Xspeed + this.Yspeed * this.Yspeed);
        double radiansAngle = Math.toRadians(this.angle);
        this.Xspeed = abs*Math.cos(radiansAngle);
        this.Yspeed = abs*Math.sin(radiansAngle);
    }

    void speeding(Boolean accel) {
        double abs = Math.sqrt(this.Xspeed * this.Xspeed + this.Yspeed * this.Yspeed);
        if (accel == true) {
            if (abs < maxSpeed) {
                abs += acceleration;
                double radiansAngle = Math.toRadians(this.angle);
                this.Xspeed = abs * Math.cos(radiansAngle);
                this.Yspeed = abs * Math.sin(radiansAngle);
            }
        }
        else{
            if (abs > 0) {
                abs -= breaking;
                double radiansAngle = Math.toRadians(this.angle);
                this.Xspeed = abs * Math.cos(radiansAngle);
                this.Yspeed = abs * Math.sin(radiansAngle);
            }
        }
    }
    void paint(Graphics g){
        double radiansAngle = Math.toRadians(this.angle);

        // Roto el coche segun el giro
        Graphics2D g2d = (Graphics2D) g;
        AffineTransform oldTransform = g2d.getTransform();
        AffineTransform newTransform = (AffineTransform) oldTransform.clone();
        newTransform.rotate(radiansAngle, x + icon.getWidth() / 2, y + icon.getHeight() / 2);
        g2d.setTransform(newTransform);

        g2d.drawImage(icon, x, y, null);
        g2d.setTransform(oldTransform);
    }
}