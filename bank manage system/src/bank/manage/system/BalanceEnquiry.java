
package bank.manage.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.*;
import java.util.Date;

public class BalanceEnquiry extends JFrame implements ActionListener{
    JButton back;
    String pinnumber;
    BalanceEnquiry(String pinnumber){
        this.pinnumber=pinnumber;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/ATMscreenimage.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        image.setBounds(0, 0, 900, 900);

        back = new JButton("Back");
        back.setBounds(355, 550, 150, 30);
        back.addActionListener(this);
        image.add(back);
        
        int balance = 0;
        Conn c = new Conn();
        try {
            ResultSet bdt = c.s.executeQuery(
                "SELECT * FROM bank where pin_number = '" + pinnumber + "'");
            while(bdt.next()) {
                int amount = Integer.parseInt(bdt.getString("amount"));
                if("Deposit".equalsIgnoreCase(bdt.getString("type").trim())) {
                    balance += Integer.parseInt(bdt.getString("amount"));
                } else {
                    balance -= Integer.parseInt(bdt.getString("amount"));
                }
            }
        } catch(Exception e) {
            System.out.println(e);
        }
        
        
        JLabel text = new JLabel("Current Account Balance is " + balance);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("Arial", Font.BOLD, 18));
        text.setBounds(185, 350, 400, 30);
        image.add(text);
        
        
        
        setSize(900, 900);
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    
    @Override
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Transaction(pinnumber).setVisible(true);
    }
    
    
    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}
