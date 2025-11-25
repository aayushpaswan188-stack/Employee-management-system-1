package employee.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main_class extends JFrame {

    public Main_class() {
        // Load background image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1120, 630, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0, 0, 1120, 630);
        add(img);

        // Heading
        JLabel heading = new JLabel("Employee Management System");
        heading.setBounds(350, 155, 400, 40);
        heading.setFont(new Font("Raleway", Font.BOLD, 25));
        img.add(heading);

        // View Employee button (MORE LEFT NOW)
        JButton view = new JButton("View Employee");
        view.setBounds(50, 250, 200, 40);  // <-- moved from 120 to 50
        view.setBackground(Color.BLACK);
        view.setForeground(Color.WHITE);
        img.add(view);

        view.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new View_Employee();
                setVisible(false);
            }
        });

        // Add Employee button (unchanged)
        JButton add = new JButton("Add Employee");
        add.setBounds(830, 250, 200, 40);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        img.add(add);

        add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
             new AddEmployee();
             setVisible(false);
            }
        });

        // Remove Employee button (unchanged)
        JButton rem = new JButton("Remove Employee");
        rem.setBounds(450, 420, 200, 40);
        rem.setBackground(Color.BLACK);
        rem.setForeground(Color.WHITE);
        img.add(rem);

        rem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new RemoveEmployee();
            }
        });

        setSize(1120, 630);
        setLocation(250, 100);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new Main_class();
    }
}
