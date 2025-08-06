package bank.manage.system;

import com.mysql.cj.protocol.Resultset;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener{
    
    JButton signin, signup;
    JTextField cardTextField;
    JPasswordField pinTextField;
    JLabel background;
    
    Login(){
        setTitle("BANK");
        setLayout(null);
        
        setSize(1200, 800);
        setLocationRelativeTo(null);

        ImageIcon bgImage = new ImageIcon(ClassLoader.getSystemResource("icons/DATABASE.jpg"));
        Image bg = bgImage.getImage().getScaledInstance(1200, 800, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(bg));
        background.setBounds(0, 0, 1200, 800);
        add(background);
        
        int centerX = getWidth() / 2;
        
        ImageIcon i1 =  new ImageIcon(ClassLoader.getSystemResource("icons/Logo.png"));
        Image i2 = i1.getImage().getScaledInstance(150, 130, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel label = new JLabel(i3);
        label.setBounds(centerX - 75, 50, 150, 130);
        background.add(label);
        
        JLabel text = new JLabel("Welcome to Bank");
        text.setFont(new Font("Osward", Font.BOLD, 45));
        text.setBounds(centerX - 200, 200, 400, 50);
        background.add(text);
        
        JLabel cardnum = new JLabel("Card No: ");
        cardnum.setFont(new Font("Raleway", Font.BOLD, 30));
        cardnum.setBounds(centerX - 250, 300, 200, 40);
        background.add(cardnum); 
        
        cardTextField = new JTextField();
        cardTextField.setBounds(centerX - 50, 300, 300, 40);
        background.add(cardTextField); 
        
        JLabel pinnum = new JLabel("PIN Number: ");
        pinnum.setFont(new Font("Raleway", Font.BOLD, 30));
        pinnum.setBounds(centerX - 250, 370, 200, 40);
        background.add(pinnum); 
        
        pinTextField = new JPasswordField();
        pinTextField.setBounds(centerX - 50, 370, 300, 40);
        background.add(pinTextField);
        
        int buttonWidth = 140;
        int buttonHeight = 40;
        int buttonSpacing = 20;
        int buttonStartX = centerX - (buttonWidth + buttonSpacing / 2);
        
        signup = new JButton("SIGN UP");
        signup.setBounds(buttonStartX, 450, buttonWidth, buttonHeight);
        signup.setBackground(new Color(0, 102, 204));
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        background.add(signup);
        
        signin = new JButton("SIGN IN");
        signin.setBounds(buttonStartX + buttonWidth + buttonSpacing, 450, buttonWidth, buttonHeight);
        signin.setBackground(new Color(34, 153, 84));
        signin.setForeground(Color.WHITE);
        signin.addActionListener(this);
        background.add(signin);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == signup){
            setVisible(false);
            new SignUpOnePage().setVisible(true);
        }
        else if(ae.getSource() == signin){
            Conn conn = new Conn();
            String cardnumber = cardTextField.getText();
            String pinnumber = pinTextField.getText();
            String query = "select  * from login where card_number = '"+cardnumber+"' and pin_number = '"+pinnumber+"'";
            try{
                ResultSet rs = conn.s.executeQuery(query);
                
                if(rs.next()){
                    setVisible(false);
                    new Transaction(pinnumber).setVisible(true);
                }
                else{
                    JOptionPane.showMessageDialog(null, "Incorrect card number or PIN");
                }
            }catch (Exception e){
                System.out.println(e);
            }
        }
    }
    
    public static void main(String args[]){
        new Login();
    }
}