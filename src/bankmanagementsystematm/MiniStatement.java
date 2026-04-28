package bankmanagementsystematm;
import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class MiniStatement extends JFrame  {

    MiniStatement(String pinnumber){

        setTitle("MiniStatement");
        setLayout(null);

        JLabel mini= new JLabel();
        add(mini);

        JLabel bank= new JLabel("National Bank Of Pakistan");
        bank.setBounds(130, 20, 200, 20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20,80,300,20);
        add(card);

        JLabel balance = new JLabel();
        balance.setBounds(20,400,300,20);
        add(balance);

        // CARD NUMBER FETCH
        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from login where pin = '"+pinnumber+"'");

            while(rs.next()){
                String cardno = rs.getString("cardnumber");

                card.setText("Card Number: "
                        + cardno.substring(0,4)
                        + "XXXXXXXX"
                        + cardno.substring(12));
            }

        }catch(Exception e){
            System.out.println(e);
        }

        // MINI STATEMENT + BALANCE
        try{

            int bal= 0;

            Conn c1  = new Conn();
            ResultSet rs = c1.s.executeQuery("SELECT * FROM bank where pin = '"+pinnumber+"'");

            String html = "<html>";

            while(rs.next()){

                html += rs.getString("date")
                        + "&nbsp;&nbsp;&nbsp;"
                        + rs.getString("type")
                        + "&nbsp;&nbsp;&nbsp;"
                        + rs.getString("amount")
                        + "<br><br>";

                if(rs.getString("type").equalsIgnoreCase("Deposit")){
                    bal += Integer.parseInt(rs.getString("amount"));
                }
                else{
                    bal -= Integer.parseInt(rs.getString("amount"));
                }

            }

            html += "</html>";

            mini.setText(html);

            balance.setText("Your Total Balance is Rs " + bal);

        }catch(Exception e){
            e.printStackTrace();
        }

        mini.setBounds(20,140,350,200);

        setSize(400,600);
        setLocation(20,20);
        getContentPane().setBackground(Color.WHITE);
        setUndecorated(true);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement("9007");
    }
}
