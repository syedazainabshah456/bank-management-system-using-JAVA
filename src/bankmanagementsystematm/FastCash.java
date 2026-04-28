package bankmanagementsystematm;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener{
    JButton deposit,withdrawal,fastcash,ministatement,pinchange,balanceenquiry,exit;
    String pinnumber;
    FastCash(String pin){
       this.pinnumber=pin;
        setLayout(null);
        ImageIcon i1 = new ImageIcon (ClassLoader.getSystemResource("bankmanagementsystematm/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(750,750, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 750, 750);
        add(image);
        
        JLabel text = new JLabel("Select WithDrawal Amount");
        text.setBounds(200,210,750,85);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,12));
        image.add(text);
        
        deposit = new JButton("Rs 100");
        deposit.setBounds(130,340 ,100 ,25 );
        deposit.addActionListener(this);
        image.add(deposit);
        
        withdrawal = new JButton("Rs 500");
        withdrawal.setBounds(300,340 ,120 ,25 );
         withdrawal.setFont(new Font("System",Font.BOLD,10));
         withdrawal.addActionListener(this);
        image.add(withdrawal);
        
        fastcash = new JButton("Rs 1000");
        fastcash.setBounds(130,370 ,100 ,25 );
        fastcash.addActionListener(this);
        image.add(fastcash);
        
        ministatement = new JButton("Rs 2000");
        ministatement.setBounds(300,370 ,120 ,25 );
        ministatement.setFont(new Font("System",Font.BOLD,10));
        ministatement.addActionListener(this);
        image.add(ministatement);
        
        pinchange = new JButton("Rs 5000");
        pinchange.setBounds(130,400 ,100 ,25 );
        pinchange.setFont(new Font("System",Font.BOLD,10));
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        balanceenquiry = new JButton("Rs 10000");
        balanceenquiry.setBounds(300,400 ,120 ,25 );
        balanceenquiry.setFont(new Font("System",Font.BOLD,10));
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);
       
        exit = new JButton("Back");
        exit.setBounds(215,430 ,100 ,25 );
        exit.setFont(new Font("System",Font.BOLD,11));
        exit.addActionListener(this);
        image.add(exit);
       
        
        setSize(750,750);
        setLocation(200,0);
        setUndecorated(true);
        setVisible(true);
 
    }
       public void actionPerformed(ActionEvent ae){
           if(ae.getSource()==exit){
              setVisible(false);
              new Transactions(pinnumber).setVisible(true);
           }else {
               String amount= ((JButton)ae.getSource()).getText().substring(3);
               Conn c = new Conn();
               try{
                   ResultSet rs = c.s.executeQuery("Select * from bank where pin = '"+pinnumber+"'");
                   int balance= 0;
                   while(rs.next()){
                       if (rs.getString("type").equals("deposit")){
                           balance += Integer.parseInt(rs.getString("amount"));
                       }else{
                            balance -= Integer.parseInt(rs.getString("amount"));
                       }
                   }
                   if(ae.getSource()!= exit && balance < Integer.parseInt(amount)){
                       JOptionPane.showMessageDialog(null,"Insufficient Balance");
                       return;
                   }
                   Date date= new Date();
                   String query = "insert into bank values('"+ pinnumber+"','"+date+"','Withdrawl','"+amount+"') ";
                   c.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Rs. "+amount+" Debited Successfully");
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
               }catch(Exception e){
                   System.out.println(e);
               }
               
           }
       
       }
    public static void main(String[] args) {
        new FastCash(" ");
    }
}
