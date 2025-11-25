//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package employee.managment.system;

import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class AddEmployee extends JFrame implements ActionListener {
    Random ran = new Random();
    int number;
    JTextField tname;
    JTextField tfname;
    JTextField taddress;
    JTextField tphone;
    JTextField taadhar;
    JTextField temail;
    JTextField tsalary;
    JTextField tdesignation;
    JLabel tempid;
    JDateChooser tdob;
    JButton add;
    JButton back;
    JComboBox Boxeducation;

    AddEmployee() {
        this.number = this.ran.nextInt(999999);
        this.getContentPane().setBackground(new Color(163, 255, 188));
        JLabel heading = new JLabel("Add Employee Detail");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("serif", 1, 25));
        this.add(heading);
        JLabel name = new JLabel("Name");
        name.setBounds(50, 150, 150, 30);
        name.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(name);
        this.tname = new JTextField();
        this.tname.setBounds(200, 150, 150, 30);
        this.tname.setBackground(new Color(177, 252, 197));
        this.add(this.tname);
        JLabel fname = new JLabel("Father's Name");
        fname.setBounds(400, 150, 150, 30);
        fname.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(fname);
        this.tfname = new JTextField();
        this.tfname.setBounds(600, 150, 150, 30);
        this.tfname.setBackground(new Color(177, 252, 197));
        this.add(this.tfname);
        JLabel dob = new JLabel("Date Of Birth");
        dob.setBounds(50, 200, 150, 30);
        dob.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(dob);
        this.tdob = new JDateChooser();
        this.tdob.setBounds(200, 200, 150, 30);
        this.tdob.setBackground(new Color(177, 252, 197));
        this.add(this.tdob);
        JLabel salary = new JLabel("Salary");
        salary.setBounds(400, 200, 150, 30);
        salary.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(salary);
        this.tsalary = new JTextField();
        this.tsalary.setBounds(600, 200, 150, 30);
        this.tsalary.setBackground(new Color(177, 252, 197));
        this.add(this.tsalary);
        JLabel address = new JLabel("Address");
        address.setBounds(50, 250, 150, 30);
        address.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(address);
        this.taddress = new JTextField();
        this.taddress.setBounds(200, 250, 150, 30);
        this.taddress.setBackground(new Color(177, 252, 197));
        this.add(this.taddress);
        JLabel phone = new JLabel("Phone");
        phone.setBounds(400, 250, 150, 30);
        phone.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(phone);
        this.tphone = new JTextField();
        this.tphone.setBounds(600, 250, 150, 30);
        this.tphone.setBackground(new Color(177, 252, 197));
        this.add(this.tphone);
        JLabel email = new JLabel("Email");
        email.setBounds(50, 300, 150, 30);
        email.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(email);
        this.temail = new JTextField();
        this.temail.setBounds(200, 300, 150, 30);
        this.temail.setBackground(new Color(177, 252, 197));
        this.add(this.temail);
        JLabel education = new JLabel("Higest Education");
        education.setBounds(400, 300, 150, 30);
        education.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(education);
        String[] items = new String[]{"BBA", "B.Tech", "BCA", "BA", "BSC", "B.COM", "MBA", "MCA", "MA", "MTech", "MSC", "PHD"};
        this.Boxeducation = new JComboBox(items);
        this.Boxeducation.setBackground(new Color(177, 252, 197));
        this.Boxeducation.setBounds(600, 300, 150, 30);
        this.add(this.Boxeducation);
        JLabel aadhar = new JLabel("Aadhar Number");
        aadhar.setBounds(400, 350, 150, 30);
        aadhar.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(aadhar);
        this.taadhar = new JTextField();
        this.taadhar.setBounds(600, 350, 150, 30);
        this.taadhar.setBackground(new Color(177, 252, 197));
        this.add(this.taadhar);
        JLabel empid = new JLabel("Employee ID");
        empid.setBounds(50, 400, 150, 30);
        empid.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(empid);
        this.tempid = new JLabel("" + this.number);
        this.tempid.setBounds(200, 400, 150, 30);
        this.tempid.setFont(new Font("SAN_SARIF", 1, 20));
        this.tempid.setForeground(Color.RED);
        this.add(this.tempid);
        JLabel designation = new JLabel("Designation");
        designation.setBounds(50, 350, 150, 30);
        designation.setFont(new Font("SAN_SERIF", 1, 20));
        this.add(designation);
        this.tdesignation = new JTextField();
        this.tdesignation.setBounds(200, 350, 150, 30);
        this.tdesignation.setBackground(new Color(177, 252, 197));
        this.add(this.tdesignation);
        this.add = new JButton("ADD");
        this.add.setBounds(450, 550, 150, 40);
        this.add.setBackground(Color.black);
        this.add.setForeground(Color.WHITE);
        this.add.addActionListener(this);
        this.add(this.add);
        this.back = new JButton("BACK");
        this.back.setBounds(250, 550, 150, 40);
        this.back.setBackground(Color.black);
        this.back.setForeground(Color.WHITE);
        this.back.addActionListener(this);
        this.add(this.back);
        this.setSize(900, 700);
        this.setLayout((LayoutManager)null);
        this.setLocation(300, 50);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.add) {
            String name = this.tname.getText();
            String fname = this.tfname.getText();
            String dob = ((JTextField)this.tdob.getDateEditor().getUiComponent()).getText();
            String salary = this.tsalary.getText();
            String address = this.taddress.getText();
            String aadhar = this.taadhar.getText();
            String phone = this.tphone.getText();
            String email = this.temail.getText();
            String education = (String)this.Boxeducation.getSelectedItem();
            String designation = this.tdesignation.getText();
            String empID = this.tempid.getText();

            try {
                conn c = new conn();
                String query = "insert into employee values('" + name + "', '" + fname + "', '" + dob + "', '" + salary + "','" + address + "', '" + phone + "', '" + email + "', '" + education + "', '" + designation + "','" + aadhar + "', '" + empID + "')";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog((Component)null, "Details added successfully");
                this.setVisible(false);
                new Main_class();
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else {
            this.setVisible(false);
            new Main_class();
        }


    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}


