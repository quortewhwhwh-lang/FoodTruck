import java.awt.*;
import javax.swing.*;

class GameImage extends JPanel{
    //extends JPanel make GameImage act like a JPanel (GameImage IS-A JPanel)
    private final String name;
    private final int length;
    private final int height;
    private final ImageIcon orginalImage;
    private final JLabel resizedImage;

    public GameImage(String n, int l, int h){
        name = n;
        length = l;
        height = h;

        orginalImage = new ImageIcon(getClass().getResource(name));
        resizedImage = new JLabel(new ImageIcon(orginalImage.getImage().getScaledInstance(length, height, Image.SCALE_SMOOTH)));
        setVisible(true);
        add(resizedImage);
    }
}
