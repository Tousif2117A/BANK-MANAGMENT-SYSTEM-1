package bank.manage.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class Signupthree extends JFrame implements ActionListener {
    
    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    String formno;
    
    Signupthree(String formno) {
        this.formno = formno;
        
        setTitle("Account Details - Step 3");
        setSize(850, 850);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 245, 250));
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setBounds(0, 0, 850, 80);
        headerPanel.setLayout(null);
        add(headerPanel);
        
        JLabel l1 = new JLabel("ACCOUNT DETAILS", SwingConstants.CENTER);
        l1.setFont(new Font("Arial", Font.BOLD, 28));
        l1.setForeground(Color.WHITE);
        l1.setBounds(0, 20, 850, 40);
        headerPanel.add(l1);
        
        // Main Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBounds(50, 100, 750, 700);
        contentPanel.setLayout(null);
        contentPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        add(contentPanel);
        
        // Account Type Section
        JLabel type = new JLabel("Account Type:");
        type.setFont(new Font("Arial", Font.BOLD, 18));
        type.setForeground(new Color(70, 70, 70));
        type.setBounds(30, 30, 200, 30);
        contentPanel.add(type);
        
        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Arial", Font.PLAIN, 16));
        r1.setBackground(Color.WHITE);
        r1.setBounds(30, 70, 250, 25);
        contentPanel.add(r1);
        
        r2 = new JRadioButton("Fixed Deposit");
        r2.setFont(new Font("Arial", Font.PLAIN, 16));
        r2.setBackground(Color.WHITE);
        r2.setBounds(300, 70, 250, 25);
        contentPanel.add(r2);
        
        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Arial", Font.PLAIN, 16));
        r3.setBackground(Color.WHITE);
        r3.setBounds(30, 110, 250, 25);
        contentPanel.add(r3);
        
        r4 = new JRadioButton("Recurring Deposit");
        r4.setFont(new Font("Arial", Font.PLAIN, 16));
        r4.setBackground(Color.WHITE);
        r4.setBounds(300, 110, 250, 25);
        contentPanel.add(r4);
        
        ButtonGroup groupaccount = new ButtonGroup();
        groupaccount.add(r1);
        groupaccount.add(r2);
        groupaccount.add(r3);
        groupaccount.add(r4);
        
        // Card Details Section
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(new Color(245, 245, 245));
        cardPanel.setBounds(20, 160, 710, 120);
        cardPanel.setLayout(null);
        cardPanel.setBorder(BorderFactory.createTitledBorder("Card Details"));
        contentPanel.add(cardPanel);
        
        JLabel cardnum = new JLabel("Card Number:");
        cardnum.setFont(new Font("Arial", Font.BOLD, 16));
        cardnum.setForeground(new Color(70, 70, 70));
        cardnum.setBounds(20, 30, 150, 25);
        cardPanel.add(cardnum);
        
        JLabel number = new JLabel("XXXX-XXXX-XXXX-3243");
        number.setFont(new Font("Arial", Font.BOLD, 16));
        number.setForeground(new Color(0, 102, 204));
        number.setBounds(180, 30, 300, 25);
        cardPanel.add(number);
        
        JLabel cardetail = new JLabel("(Your 16 Digit Card Number)");
        cardetail.setFont(new Font("Arial", Font.ITALIC, 12));
        cardetail.setForeground(Color.GRAY);
        cardetail.setBounds(180, 55, 200, 15);
        cardPanel.add(cardetail);
        
        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Arial", Font.BOLD, 16));
        pin.setForeground(new Color(70, 70, 70));
        pin.setBounds(20, 80, 150, 25);
        cardPanel.add(pin);
        
        JLabel pinnumber = new JLabel("XXXX");
        pinnumber.setFont(new Font("Arial", Font.BOLD, 16));
        pinnumber.setForeground(new Color(0, 102, 204));
        pinnumber.setBounds(180, 80, 300, 25);
        cardPanel.add(pinnumber);
        
        JLabel pindetail = new JLabel("(4 Digit PIN Code)");
        pindetail.setFont(new Font("Arial", Font.ITALIC, 12));
        pindetail.setForeground(Color.GRAY);
        pindetail.setBounds(180, 105, 150, 15);
        cardPanel.add(pindetail);
        
        // Services Section
        JPanel servicesPanel = new JPanel();
        servicesPanel.setBackground(new Color(245, 245, 245));
        servicesPanel.setBounds(20, 300, 710, 250);
        servicesPanel.setLayout(null);
        servicesPanel.setBorder(BorderFactory.createTitledBorder("Services Required"));
        contentPanel.add(servicesPanel);
        
        c1 = new JCheckBox("ATM Card");
        c1.setBackground(new Color(245, 245, 245));
        c1.setFont(new Font("Arial", Font.PLAIN, 16));
        c1.setBounds(20, 30, 200, 25);
        servicesPanel.add(c1);
        
        c2 = new JCheckBox("Internet Banking");
        c2.setBackground(new Color(245, 245, 245));
        c2.setFont(new Font("Arial", Font.PLAIN, 16));
        c2.setBounds(250, 30, 200, 25);
        servicesPanel.add(c2);
        
        c3 = new JCheckBox("Mobile Banking");
        c3.setBackground(new Color(245, 245, 245));
        c3.setFont(new Font("Arial", Font.PLAIN, 16));
        c3.setBounds(20, 70, 200, 25);
        servicesPanel.add(c3);

        c4 = new JCheckBox("Email & SMS Alerts");
        c4.setBackground(new Color(245, 245, 245));
        c4.setFont(new Font("Arial", Font.PLAIN, 16));
        c4.setBounds(250, 70, 200, 25);
        servicesPanel.add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setBackground(new Color(245, 245, 245));
        c5.setFont(new Font("Arial", Font.PLAIN, 16));
        c5.setBounds(20, 110, 200, 25);
        servicesPanel.add(c5);

        c6 = new JCheckBox("E-Statement");
        c6.setBackground(new Color(245, 245, 245));
        c6.setFont(new Font("Arial", Font.PLAIN, 16));
        c6.setBounds(250, 110, 200, 25);
        servicesPanel.add(c6);
        
        // Agreement Section
        c7 = new JCheckBox("I hereby declare that all the information provided is correct");
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("Arial", Font.BOLD, 14));
        c7.setForeground(new Color(70, 70, 70));
        c7.setBounds(30, 570, 700, 30);
        contentPanel.add(c7);
        
        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBounds(20, 620, 710, 60);
        buttonPanel.setLayout(new GridLayout(1, 2, 30, 0));
        contentPanel.add(buttonPanel);
        
        submit = new JButton("SUBMIT");
        submit.setBackground(new Color(0, 102, 204));
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Arial", Font.BOLD, 16));
        submit.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        submit.addActionListener(this);
        buttonPanel.add(submit);
        
        cancel = new JButton("CANCEL");
        cancel.setBackground(new Color(204, 0, 0));
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Arial", Font.BOLD, 16));
        cancel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        cancel.addActionListener(this);
        buttonPanel.add(cancel);
        
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String accounttype = null;
            if (r1.isSelected()) {
                accounttype = "Saving Account";
            } else if (r2.isSelected()) {
                accounttype = "Fixed Deposit";
            } else if (r3.isSelected()) {
                accounttype = "Current Account";
            } else if (r4.isSelected()) {
                accounttype = "Recurring Deposit Account";
            }
            
            Random randomnumber = new Random();
            String cardnumber = "" + Math.abs((randomnumber.nextLong() % 90000000L) + 3010780000000000L);
            String pinnumber = "" + Math.abs((randomnumber.nextLong() % 9000L) + 1000L);
            
            String facility = "";
            if (c1.isSelected()) {
                facility = facility + " ATM Card, ";
            }
            if (c2.isSelected()) {
                facility = facility + " Internet Banking, ";
            }
            if (c3.isSelected()) {
                facility = facility + " Mobile Banking, ";
            }
            if (c4.isSelected()) {
                facility = facility + " Mail & SMS Alerts, ";
            }
            if (c5.isSelected()) {
                facility = facility + " Cheque Book, ";
            }
            if (c6.isSelected()) {
                facility = facility + " E-Statement, ";
            }
            if (c7.isSelected()) {
                facility = facility + " Agreement Confirmed";
            }
            
            try {
                if (accounttype.equals("")) {
                    JOptionPane.showMessageDialog(null, "Account Type is required");
                } else if (!c7.isSelected()) {
                    JOptionPane.showMessageDialog(null, "Please agree to the declaration");
                } else {
                    Conn conn = new Conn();
                    String query1 = "insert into signupthree values('" + formno + "', '" + accounttype + "', '" + cardnumber + "', '" + pinnumber + "', '" + facility + "')";
                    String query2 = "insert into login values('" + formno + "','" + cardnumber + "', '" + pinnumber + "')";
                    conn.s.executeUpdate(query1);
                    conn.s.executeUpdate(query2);
                    
                    JOptionPane.showMessageDialog(null, "Card Number: " + cardnumber + "\nPIN: " + pinnumber);
                    
                    // Close the current window and open login page
                    this.dispose();
                    new Login().setVisible(true);
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        } else if (ae.getSource() == cancel) {
            this.dispose();
            new Login().setVisible(true);
        }
    }
    
    public static void main(String[] args) {
        new Signupthree("");
    }
}