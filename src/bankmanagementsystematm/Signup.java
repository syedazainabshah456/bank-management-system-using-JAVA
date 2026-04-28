package bankmanagementsystematm;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;

public class Signup extends JFrame implements ActionListener {

    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12;
    JTextField t1,t2,t3,t4,t5,t6,t7;
    JRadioButton r1,r2,r3,r4,r5;
    JButton b;
    JDateChooser dateChooser;

    Random ran = new Random();
    long first4 = (ran.nextLong() % 9000L) + 1000L;
    String first = "" + Math.abs(first4);

    Signup() {

        setTitle("NEW ACCOUNT APPLICATION FORM");

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        setContentPane(scroll);

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("bankmanagementsystematm/bank-vector-icon.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel logo = new JLabel(new ImageIcon(i2));
        logo.setBounds(20, 10, 100, 100);
        panel.add(logo);

        l1 = new JLabel("APPLICATION FORM NO. " + first);
        l1.setFont(new Font("Raleway", Font.BOLD, 38));
        l1.setBounds(140, 20, 600, 40);
        panel.add(l1);

        l2 = new JLabel("Page 1: Personal Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(290, 80, 400, 30);
        panel.add(l2);

        l3 = new JLabel("Name:");
        l3.setBounds(100, 140, 200, 30);
        panel.add(l3);

        t1 = new JTextField();
        t1.setBounds(300, 140, 400, 30);
        panel.add(t1);

        l4 = new JLabel("Father's Name:");
        l4.setBounds(100, 190, 200, 30);
        panel.add(l4);

        t2 = new JTextField();
        t2.setBounds(300, 190, 400, 30);
        panel.add(t2);

        l5 = new JLabel("Date of Birth:");
        l5.setBounds(100, 240, 200, 30);
        panel.add(l5);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 240, 400, 30);
        panel.add(dateChooser);

        l6 = new JLabel("Gender:");
        l6.setBounds(100, 290, 200, 30);
        panel.add(l6);

        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");
        r1.setBounds(300, 290, 100, 30);
        r2.setBounds(420, 290, 100, 30);
        r1.setBackground(Color.WHITE);
        r2.setBackground(Color.WHITE);

        ButtonGroup gender = new ButtonGroup();
        gender.add(r1);
        gender.add(r2);

        panel.add(r1);
        panel.add(r2);

        l7 = new JLabel("Email Address:");
        l7.setBounds(100, 340, 200, 30);
        panel.add(l7);

        t3 = new JTextField();
        t3.setBounds(300, 340, 400, 30);
        panel.add(t3);

        l8 = new JLabel("Marital Status:");
        l8.setBounds(100, 390, 200, 30);
        panel.add(l8);

        r3 = new JRadioButton("Married");
        r4 = new JRadioButton("Unmarried");
        r5 = new JRadioButton("Other");

        r3.setBounds(300, 390, 100, 30);
        r4.setBounds(420, 390, 120, 30);
        r5.setBounds(560, 390, 100, 30);

        r3.setBackground(Color.WHITE);
        r4.setBackground(Color.WHITE);
        r5.setBackground(Color.WHITE);

        ButtonGroup marital = new ButtonGroup();
        marital.add(r3);
        marital.add(r4);
        marital.add(r5);

        panel.add(r3);
        panel.add(r4);
        panel.add(r5);

        l9 = new JLabel("Address:");
        l9.setBounds(100, 440, 200, 30);
        panel.add(l9);

        t4 = new JTextField();
        t4.setBounds(300, 440, 400, 30);
        panel.add(t4);

        l10 = new JLabel("City:");
        l10.setBounds(100, 490, 200, 30);
        panel.add(l10);

        t5 = new JTextField();
        t5.setBounds(300, 490, 400, 30);
        panel.add(t5);

        l11 = new JLabel("Pin Code:");
        l11.setBounds(100, 540, 200, 30);
        panel.add(l11);

        t6 = new JTextField();
        t6.setBounds(300, 540, 400, 30);
        panel.add(t6);

        l12 = new JLabel("State:");
        l12.setBounds(100, 590, 200, 30);
        panel.add(l12);

        t7 = new JTextField();
        t7.setBounds(300, 590, 400, 30);
        panel.add(t7);

        b = new JButton("Next");
        b.setBounds(620, 660, 80, 30);
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        b.addActionListener(this);
        panel.add(b);

        panel.setPreferredSize(new Dimension(850, 750));

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        String formno = first;
        String name = t1.getText();
        String fname = t2.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();

        String gender = r1.isSelected() ? "Male" : r2.isSelected() ? "Female" : "";
        String email = t3.getText();
        String marital = r3.isSelected() ? "Married"
                : r4.isSelected() ? "Unmarried"
                : r5.isSelected() ? "Other" : "";

        String address = t4.getText();
        String city = t5.getText();
        String pincode = t6.getText();
        String state = t7.getText();

        try {
            if (name.equals("") || pincode.equals("")) {
                JOptionPane.showMessageDialog(null, "Fill all required fields");
            } else {
                Conn c1 = new Conn();
                String q1 = "insert into signup values('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + marital + "','" + address + "','" + city + "','" + pincode + "','" + state + "')";
                c1.s.executeUpdate(q1);

                JOptionPane.showMessageDialog(null, "Data Saved Successfully");

                // 🔕 Signup2 filhaal comment
                 new Signup2(first).setVisible(true);
                 setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup();
        Conn c1 = new Conn();
        if (c1.s == null) {
    JOptionPane.showMessageDialog(null, "DB NOT CONNECTED");
} else {
    JOptionPane.showMessageDialog(null, "DB CONNECTED SUCCESSFULLY");
}

        
    }
    
    
}
