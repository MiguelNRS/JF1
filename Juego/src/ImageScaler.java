import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class ImageScaler {

    public static ImageIcon scaleImageIcon(ImageIcon icon, int width, int height) {
        Image image = icon.getImage();
        Image scaledImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }
}
