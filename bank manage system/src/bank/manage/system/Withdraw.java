package bank.manage.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Withdraw extends JFrame implements ActionListener {
    JButton withdraw, back;
    JTextField amount;
    String pinnumber;

    Withdraw(String pinnumber) {
        this.pinnumber = pinnumber;

        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/ATMscreenimage.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        image.setBounds(0, 0, 900, 900);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel text = new JLabel("Enter the withdrawal amount:");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("Arial", Font.BOLD, 16));
        text.setBounds(250, 320, 700, 35);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Arial", Font.BOLD, 25));
        amount.setBounds(170, 400, 340, 30);
        image.add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(355, 510, 150, 30);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("Back");
        back.setBounds(355, 550, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == withdraw) {
            String number = amount.getText().trim();

            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Enter an amount to withdraw");
                return;
            }

            if (!number.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Please enter a valid numeric amount");
                return;
            }

            if (pinnumber == null || pinnumber.trim().equals("")) {
                JOptionPane.showMessageDialog(null, "PIN number is not set properly");
                return;
            }

            try {
                Conn conn = new Conn();
                String query = "INSERT INTO bank (pin_number, type, amount) VALUES (" + pinnumber + ", 'Withdrawal', " + number + ")";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "BDT " + number + " Withdrawn Successfully");
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);
            } catch (Exception e) {
                System.out.println(e);
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        // Pass a valid PIN here for testing, e.g. "1234"
        new Withdraw("1234");
    }
}
