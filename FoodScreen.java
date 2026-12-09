import javax.swing.*;
import java.awt.*;

public interface FoodScreen {
    // don't use this this causes error also talk to baba
    JPanel foodItems = new JPanel(new GridLayout(4,2));

    JPanel returnMenuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton returnToMenu = new JButton("Return to Menu");

}
