package employee.management.system;

import employee.managment.system.Main_class;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton login, back;
    JLabel background;

    public Login() {

        setSize(600, 300);
        setLocation(450, 200);
        setLayout(null);
        setResizable(false);

        // ---------------- Background Image ----------------
        ImageIcon bgIcon = new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image bgImage = bgIcon.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        ImageIcon finalBg = new ImageIcon(bgImage);

        background = new JLabel(finalBg);
        background.setBounds(0, 0, 600, 300);
        add(background);
        // ---------------------------------------------------

        JLabel username = new JLabel("Username");
        username.setBounds(40, 20, 100, 30);
        username.setForeground(Color.WHITE);
        background.add(username);

        userField = new JTextField();
        userField.setBounds(150, 20, 150, 30);
        background.add(userField);

        JLabel password = new JLabel("Password");
        password.setBounds(40, 70, 100, 30);
        password.setForeground(Color.WHITE);
        background.add(password);

        passField = new JPasswordField();
        passField.setBounds(150, 70, 150, 30);
        background.add(passField);

        login = new JButton("LOGIN");
        login.setBounds(150, 140, 150, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        background.add(login);

        back = new JButton("BACK");
        back.setBounds(150, 200, 150, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        background.add(back);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == login) {
            String user = userField.getText();
            String pass = new String(passField.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter username and password");
                return;
            }

            if (user.equals("Aayush") && pass.equals("123456789")) {
                JOptionPane.showMessageDialog(null, "Login Successful!");
                setVisible(false);
                new Main_class();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Username or Password");
            }
        }

        if (e.getSource() == back) {
            dispose();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
