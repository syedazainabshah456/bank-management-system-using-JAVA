package bankmanagementsystematm;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;

public class Signup3 extends JFrame implements ActionListener{
    
    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12;
    JRadioButton r1,r2,r3,r4;
    JButton b1,b2;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    String formno;

    Signup3(String formno){
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 3");

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("bankmanagementsystematm/bank-vector-icon.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l14 = new JLabel(i3);
        l14.setBounds(120, 0, 100, 100);
        add(l14);

        l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));

        l2 = new JLabel("Account Type:");
        l2.setFont(new Font("Raleway", Font.BOLD, 18));

        l3 = new JLabel("Card Number:");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));

        l4 = new JLabel("XXXX-XXXX-XXXX-4184");
        l4.setFont(new Font("Raleway", Font.BOLD, 18));

        l5 = new JLabel("(Your 16-digit Card number)");
        l5.setFont(new Font("Raleway", Font.BOLD, 12));

        l6 = new JLabel("It would appear on ATM Card/Cheque Book and Statements");
        l6.setFont(new Font("Raleway", Font.BOLD, 12));

        l7 = new JLabel("PIN:");
        l7.setFont(new Font("Raleway", Font.BOLD, 18));

        l8 = new JLabel("XXXX");
        l8.setFont(new Font("Raleway", Font.BOLD, 18));

        l9 = new JLabel("(4-digit password)");
        l9.setFont(new Font("Raleway", Font.BOLD, 12));

        l10 = new JLabel("Services Required:");
        l10.setFont(new Font("Raleway", Font.BOLD, 18));

        l11 = new JLabel("Form No:");
        l11.setFont(new Font("Raleway", Font.BOLD, 14));

        l12 = new JLabel(formno);
        l12.setFont(new Font("Raleway", Font.BOLD, 14));

        b1 = new JButton("Submit");
        b1.setFont(new Font("Raleway", Font.BOLD, 14));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);

        b2 = new JButton("Cancel");
        b2.setFont(new Font("Raleway", Font.BOLD, 14));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);

        c1 = new JCheckBox("ATM CARD");
        c2 = new JCheckBox("Internet Banking");
        c3 = new JCheckBox("Mobile Banking");
        c4 = new JCheckBox("EMAIL Alerts");
        c5 = new JCheckBox("Cheque Book");
        c6 = new JCheckBox("E-Statement");
        c7 = new JCheckBox(
                "I hereby declare that the above entered details are correct.", true);

        JCheckBox[] cbs = {c1,c2,c3,c4,c5,c6,c7};
        for(JCheckBox cb : cbs){
            cb.setBackground(Color.WHITE);
            cb.setFont(new Font("Raleway", Font.BOLD, 16));
        }
        c7.setFont(new Font("Raleway", Font.BOLD, 12));

        r1 = new JRadioButton("Saving Account");
        r2 = new JRadioButton("Fixed Deposit Account");
        r3 = new JRadioButton("Current Account");
        r4 = new JRadioButton("Recurring Deposit Account");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1); bg.add(r2); bg.add(r3); bg.add(r4);

        JRadioButton[] rbs = {r1,r2,r3,r4};
        for(JRadioButton rb : rbs){
            rb.setBackground(Color.WHITE);
            rb.setFont(new Font("Raleway", Font.BOLD, 16));
        }

        setLayout(null);

        // ===== FIXED BOUNDS =====
        l11.setBounds(650,10,70,30);
        l12.setBounds(720,10,80,30);

        l1.setBounds(260,40,400,40);
        l2.setBounds(100,120,200,30);

        r1.setBounds(100,160,200,30);
        r2.setBounds(350,160,300,30);
        r3.setBounds(100,200,250,30);
        r4.setBounds(350,200,300,30);

        l3.setBounds(100,250,200,30);
        l4.setBounds(330,250,250,30);
        l5.setBounds(100,280,200,20);
        l6.setBounds(330,280,500,20);

        l7.setBounds(100,320,200,30);
        l8.setBounds(330,320,200,30);
        l9.setBounds(100,350,200,20);

        l10.setBounds(100,390,200,30);

        c1.setBounds(100,430,200,30);
        c2.setBounds(350,430,200,30);
        c3.setBounds(100,470,200,30);
        c4.setBounds(350,470,200,30);
        c5.setBounds(100,510,200,30);
        c6.setBounds(350,510,200,30);

        c7.setBounds(100,550,600,20);

        b1.setBounds(250,590,100,30);
        b2.setBounds(420,590,100,30);

        // ===== ADD =====
        add(l11); add(l12); add(l1); add(l2);
        add(r1); add(r2); add(r3); add(r4);
        add(l3); add(l4); add(l5); add(l6);
        add(l7); add(l8); add(l9); add(l10);
        add(c1); add(c2); add(c3); add(c4);
        add(c5); add(c6); add(c7);
        add(b1); add(b2);

        getContentPane().setBackground(Color.WHITE);

        // ===== FINAL SIZE =====
        setSize(850, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);

        b1.addActionListener(this);
        b2.addActionListener(this);
    }

   public void actionPerformed(ActionEvent ae){
        String atype = null;
        if(r1.isSelected()){ 
            atype = "Saving Account";
        }
        else if(r2.isSelected()){ 
            atype = "Fixed Deposit Account";
        }
        else if(r3.isSelected()){ 
            atype = "Current Account";
        }else if(r4.isSelected()){ 
            atype = "Recurring Deposit Account";
        }
        
        Random ran = new Random();
        long first7 = (ran.nextLong() % 90000000L) + 5040936000000000L;
        String cardno = "" + Math.abs(first7);
        
        long first3 = (ran.nextLong() % 9000L) + 1000L;
        String pin = "" + Math.abs(first3);
        
        String facility = "";
        if(c1.isSelected()){ 
            facility = facility + " ATM Card";
        }
        if(c2.isSelected()){ 
            facility = facility + " Internet Banking";
        }
        if(c3.isSelected()){ 
            facility = facility + " Mobile Banking";
        }
        if(c4.isSelected()){ 
            facility = facility + " EMAIL Alerts";
        }
        if(c5.isSelected()){ 
            facility = facility + " Cheque Book";
        }
        if(c6.isSelected()){ 
            facility = facility + " E-Statement";
        }
        
        try{
            if(ae.getSource()==b1){
                
                if(atype.equals("")){
                    JOptionPane.showMessageDialog(null, "Fill all the required fields");
                }else{
                    Conn c1 = new Conn();
                    String q1 = "insert into signup3 values('"+formno+"','"+atype+"','"+cardno+"','"+pin+"','"+facility+"')";  
                    String q2 = "insert into login values('"+formno+"','"+cardno+"','"+pin+"')";
                    c1.s.executeUpdate(q1);
                    c1.s.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null, "Card Number: " + cardno + "\n Pin:"+ pin);
                    
                    new Deposit(pin).setVisible(true);
                    setVisible(false);
                }
            
            }else if(ae.getSource()==b2){
                System.exit(0);
            }
            
        }catch(Exception ex){
            ex.printStackTrace();
        }

}
   
    public static void main(String[] args){
        new Signup3("1234").setVisible(true);
    }}
