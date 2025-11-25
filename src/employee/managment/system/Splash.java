package employee.managment.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {

    Splash() {
        // Load and scale the image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front.gif"));
        Image i2 = i1.getImage().getScaledInstance(1170, 650, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        // Add image to label
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1170, 650);
        add(image);

        // Frame settings
        setSize(1170, 650);
        setLocation(200, 50);
        setLayout(null);
        setVisible(true);
        setResizable(false);

        // Pause for 5 seconds then hide splash and open Login
        try {
            Thread.sleep(5000);
            setVisible(false);
            new employee.management.system.Login(); // Launch the login screen
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Splash();
    }
}
