import java.awt.*;
import javax.swing.*;

class GameImage extends JPanel{
    //extends JPanel make GameImage act like a JPanel (GameImage IS-A JPanel)
    private final String NAME;
    private final double SCALE;
    private final ImageIcon orginalImage;
    private final JLabel resizedImage;

    public GameImage(String n, double s){
        NAME = n;
        SCALE = s;

        orginalImage = new ImageIcon(getClass().getResource(NAME));
        resizedImage = new JLabel(new ImageIcon(orginalImage.getImage().getScaledInstance(
                (int)(orginalImage.getIconWidth() * SCALE), (int)(orginalImage.getIconHeight() * SCALE), Image.SCALE_SMOOTH)));
        setVisible(true);
        add(resizedImage);
    }
}