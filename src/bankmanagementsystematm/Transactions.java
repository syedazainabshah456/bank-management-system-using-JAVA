package bankmanagementsystematm;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Transactions extends JFrame implements ActionListener{
    JButton deposit,withdrawal,fastcash,ministatement,pinchange,balanceenquiry,exit;
    String pinnumber;
    Transactions(String pin){
       this.pinnumber=pin;
        setLayout(null);
        ImageIcon i1 = new ImageIcon (ClassLoader.getSystemResource("bankmanagementsystematm/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(750,750, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 750, 750);
        add(image);
        
        JLabel text = new JLabel("Please enter your transaction");
        text.setBounds(200,210,750,85);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,12));
        image.add(text);
        
        deposit = new JButton("Deposit");
        deposit.setBounds(130,340 ,100 ,25 );
        deposit.addActionListener(this);
        image.add(deposit);
        
        withdrawal = new JButton("Cash Withdrawal");
        withdrawal.setBounds(300,340 ,120 ,25 );
         withdrawal.setFont(new Font("System",Font.BOLD,10));
         withdrawal.addActionListener(this);
        image.add(withdrawal);
        
        fastcash = new JButton("FastCash");
        fastcash.setBounds(130,370 ,100 ,25 );
        fastcash.addActionListener(this);
        image.add(fastcash);
        
        ministatement = new JButton("Ministatement");
        ministatement.setBounds(300,370 ,120 ,25 );
        ministatement.setFont(new Font("System",Font.BOLD,10));
        ministatement.addActionListener(this);
        image.add(ministatement);
        
        pinchange = new JButton("Pinchange");
        pinchange.setBounds(130,400 ,100 ,25 );
        pinchange.setFont(new Font("System",Font.BOLD,10));
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        balanceenquiry = new JButton("Balance Enquiry");
        balanceenquiry.setBounds(300,400 ,120 ,25 );
        balanceenquiry.setFont(new Font("System",Font.BOLD,10));
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);
       
        exit = new JButton("Exit");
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
               System.exit(0);
           }else if (ae.getSource()== deposit){
               setVisible(false);
               new Deposit(pinnumber).setVisible(true);
           }else if(ae.getSource()== withdrawal){
               setVisible(false);
               new Withdrawal(pinnumber).setVisible(true);
           }else if ( ae.getSource()== fastcash){
               setVisible(false);
               new FastCash(pinnumber).setVisible(true);
           }else if(ae.getSource()== pinchange){
               setVisible(false);
               new PinChange(pinnumber).setVisible(true);
           }else if(ae.getSource()== balanceenquiry){
               setVisible(false);
               new BalanceEnquiry(pinnumber).setVisible(true);
           }else if(ae.getSource()== ministatement){
               new MiniStatement(pinnumber).setVisible(true); 
           }
       
       }
    public static void main(String[] args) {
        new Transactions(" ");
    }
}
