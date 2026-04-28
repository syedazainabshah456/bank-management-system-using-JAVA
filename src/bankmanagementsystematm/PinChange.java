
package bankmanagementsystematm;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class PinChange extends JFrame implements ActionListener  {
    JPasswordField pin,retextField;
    JButton change,back;
    String pinnumber;
    
    PinChange(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);
        ImageIcon i1 = new ImageIcon (ClassLoader.getSystemResource("bankmanagementsystematm/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(750,750, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 750, 750);
        add(image);
        
        JLabel text = new JLabel("Change Your Pin");
        text.setBounds(220,210,750,85);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
        JLabel pintext = new JLabel("Enter Your New Pin");
        pintext.setBounds(130,280,750,85);
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("System",Font.BOLD,11));
        image.add(pintext);
        
        pin = new JPasswordField();
        pin.setFont(new Font("Raleway",Font.BOLD,16));
        pin.setBounds(250,310,170,20);
        image.add(pin);
        
        
        JLabel repin = new JLabel("Re-Enter New Pin");
        repin.setBounds(130,320,750,85);
        repin.setForeground(Color.WHITE);
        repin.setFont(new Font("System",Font.BOLD,11));
        image.add(repin);
        
        retextField = new JPasswordField();
        retextField.setFont(new Font("Raleway",Font.BOLD,16));
        retextField.setBounds(250,350,170,20);
        retextField.addActionListener(this);
        image.add(retextField);
        
        
        change = new JButton("CHANGE");
        change.setBounds(130,400 ,100 ,25 );
        change.addActionListener(this);
        image.add(change);
        
        back = new JButton("BACK");
        back.setBounds(290,400 ,100 ,25 );
        back.addActionListener(this);
        image.add(back);
        
        
        setSize(750,750);
        setLocation(200,0);
        setUndecorated(true);
        setVisible(true);
   }
    
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource()== change){
               try{
                String npin = pin.getText();
                String rpin = retextField.getText();

                if(!npin.equals(rpin)){
                    JOptionPane.showMessageDialog(null,"Entered pin doesn't match");
                    return;
                }
                if(npin.equals("")){
                    JOptionPane.showMessageDialog(null,"Please enter PIN");
                    return;
                }
                
                if(npin.equals("")){
                    JOptionPane.showMessageDialog(null,"Please reenter new PIN");
                    return;
                }
                Conn conn = new Conn();
                String query1= "Update bank set pin = '"+rpin+"'where pin ='"+pinnumber+"' ";
                String query2= "Update login set pin = '"+rpin+"'where pin ='"+pinnumber+"' ";
                String query3= "Update signup3 set pin = '"+rpin+"'where pin ='"+pinnumber+"' ";
                    
                conn.s.executeUpdate(query1);
                conn.s.executeUpdate(query2);
                conn.s.executeUpdate(query3);
                
                JOptionPane.showMessageDialog(null,"PIN changed Successfully");
                setVisible(false);
                new Transactions(rpin).setVisible(true);

                    
            }  catch(Exception e){
            System.out.println(e);
        }
            
        }else{
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
       
            
    }
    
    public static void main(String[] args) {
        new PinChange("").setVisible(true);
    }
}
