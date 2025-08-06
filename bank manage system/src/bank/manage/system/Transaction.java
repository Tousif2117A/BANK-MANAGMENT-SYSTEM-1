package bank.manage.system;
import java.util.Locale;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.*;

public class Transaction extends JFrame implements ActionListener{
    //wrote constructor beacause whenever i run the file and creat object of
    //class so that getting the frame
    JButton deposit, withdrawal, fastcash, pinchange, balance,
            exit, miniStatement;
    String pinnumber;
    
    Transaction(String pinnumber){
        this.pinnumber = pinnumber;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/ATMscreenimage.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        image.setBounds(0, 0, 900, 900);
        
        JLabel text = new JLabel("Please Select Your Transaction");
        text.setBounds(225, 320, 700, 35);
        image.add(text);
        text.setForeground(Color.WHITE);
        text.setFont(new Font ("Arial", Font.BOLD, 16));
        
        deposit = new JButton("Deposit");
        deposit.setBounds(170, 450, 150, 29);
        deposit.addActionListener(this);
        image.add(deposit);

        withdrawal = new JButton("Cash Withdrawal");
        withdrawal.setBounds(360, 450, 150, 28);
        withdrawal.addActionListener(this);
        image.add(withdrawal);

        balance = new JButton("Check Balance");
        balance.setBounds(360, 488, 150, 28);
        balance.addActionListener(this);
        image.add(balance);
        
        exit = new JButton("Exit");
        exit.setBounds(170, 488, 150, 28);
        exit.addActionListener(this);
        image.add(exit);

        setSize(900, 900);
        setLocationRelativeTo(null);
        setLayout(null);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);

        setVisible(true);
    }     
    @Override
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == exit){
            System.exit(0);
        }
        else if(ae.getSource() == deposit){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        }
        else if(ae.getSource() == withdrawal){
            setVisible(false);
            new Withdraw(pinnumber).setVisible(true);
        }

        else if(ae.getSource() == balance){
            setVisible(false);
            new BalanceEnquiry(pinnumber).setVisible(true);
        }
    }      
    public static void main(String[] args) {
        new Transaction("");
    }
}