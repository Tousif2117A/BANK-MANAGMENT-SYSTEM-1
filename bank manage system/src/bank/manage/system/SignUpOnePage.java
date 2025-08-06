package bank.manage.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class SignUpOnePage extends JFrame implements ActionListener {
    long random;
    JTextField nameTextField, fatherNameTextField, dobTextField, emailTextField, 
               addressTextField, cityTextField, stateTextField, zipcodeTextField;
    JButton next;
    JRadioButton male, female, other, Married, Unmarried;

    public SignUpOnePage() {
        setTitle("New Account Application - Step 1");
        setSize(850, 900);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 245, 250));
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Random randomnum = new Random();
        random = Math.abs(randomnum.nextLong() % 9001L + 1000L);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setBounds(0, 0, 850, 100);
        headerPanel.setLayout(null);
        add(headerPanel);
        
        JLabel formnum = new JLabel("APPLICATION NO: " + random, SwingConstants.CENTER);
        formnum.setFont(new Font("Arial", Font.BOLD, 28));
        formnum.setForeground(Color.WHITE);
        formnum.setBounds(0, 20, 850, 40);
        headerPanel.add(formnum);
        
        JLabel PersonalDetails = new JLabel("PERSONAL DETAILS", SwingConstants.CENTER);
        PersonalDetails.setFont(new Font("Arial", Font.BOLD, 22));
        PersonalDetails.setForeground(Color.WHITE);
        PersonalDetails.setBounds(0, 60, 850, 30);
        headerPanel.add(PersonalDetails);

        // Main Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBounds(50, 120, 750, 700);
        contentPanel.setLayout(null);
        contentPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        add(contentPanel);

        // Name
        JLabel name = new JLabel("Name:");
        name.setFont(new Font("Arial", Font.PLAIN, 16));
        name.setForeground(new Color(70, 70, 70));
        name.setBounds(30, 30, 200, 30);
        contentPanel.add(name);
        
        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        nameTextField.setBounds(250, 30, 450, 30);
        contentPanel.add(nameTextField);
        
        // Father's Name
        JLabel fatherName = new JLabel("Father's Name:");
        fatherName.setFont(new Font("Arial", Font.PLAIN, 16));
        fatherName.setForeground(new Color(70, 70, 70));
        fatherName.setBounds(30, 80, 200, 30);
        contentPanel.add(fatherName);
        
        fatherNameTextField = new JTextField();
        fatherNameTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        fatherNameTextField.setBounds(250, 80, 450, 30);
        contentPanel.add(fatherNameTextField);

        // Date of Birth
        JLabel dob = new JLabel("Date of Birth:");
        dob.setFont(new Font("Arial", Font.PLAIN, 16));
        dob.setForeground(new Color(70, 70, 70));
        dob.setBounds(30, 130, 200, 30);
        contentPanel.add(dob);
        
        dobTextField = new JTextField();
        dobTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        dobTextField.setBounds(250, 130, 450, 30);
        contentPanel.add(dobTextField);
        
        // Gender
        JLabel gender = new JLabel("Gender:");
        gender.setFont(new Font("Arial", Font.PLAIN, 16));
        gender.setForeground(new Color(70, 70, 70));
        gender.setBounds(30, 180, 200, 30);
        contentPanel.add(gender);
        
        female = new JRadioButton("Female");
        female.setBounds(250, 180, 80, 30);
        female.setBackground(Color.WHITE);
        female.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(female);
        
        male = new JRadioButton("Male");
        male.setBounds(350, 180, 80, 30);
        male.setBackground(Color.WHITE);
        male.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(male);
        
        ButtonGroup gendergroup = new ButtonGroup();
        gendergroup.add(female);
        gendergroup.add(male);

        // Email
        JLabel email = new JLabel("Email:");
        email.setFont(new Font("Arial", Font.PLAIN, 16));
        email.setForeground(new Color(70, 70, 70));
        email.setBounds(30, 230, 200, 30);
        contentPanel.add(email);

        emailTextField = new JTextField();
        emailTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        emailTextField.setBounds(250, 230, 450, 30);
        contentPanel.add(emailTextField);

        // Marital Status
        JLabel maritalStatus = new JLabel("Marital Status:");
        maritalStatus.setFont(new Font("Arial", Font.PLAIN, 16));
        maritalStatus.setForeground(new Color(70, 70, 70));
        maritalStatus.setBounds(30, 280, 200, 30);
        contentPanel.add(maritalStatus);
        
        Married = new JRadioButton("Married");
        Married.setBounds(250, 280, 100, 30);
        Married.setBackground(Color.WHITE);
        Married.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(Married);
        
        Unmarried = new JRadioButton("Unmarried");
        Unmarried.setBounds(370, 280, 100, 30);
        Unmarried.setBackground(Color.WHITE);
        Unmarried.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(Unmarried);
        
        other = new JRadioButton("Other");
        other.setBounds(490, 280, 100, 30);
        other.setBackground(Color.WHITE);
        other.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(other);
        
        ButtonGroup mgroup = new ButtonGroup();
        mgroup.add(Married);
        mgroup.add(Unmarried);
        mgroup.add(other);
        
        // Address Section
        JLabel addressSection = new JLabel("Address Information");
        addressSection.setFont(new Font("Arial", Font.BOLD, 18));
        addressSection.setForeground(new Color(0, 102, 204));
        addressSection.setBounds(30, 330, 300, 30);
        contentPanel.add(addressSection);
        
        // Address
        JLabel address = new JLabel("Address:");
        address.setFont(new Font("Arial", Font.PLAIN, 16));
        address.setForeground(new Color(70, 70, 70));
        address.setBounds(30, 370, 200, 30);
        contentPanel.add(address);
        
        addressTextField = new JTextField();
        addressTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        addressTextField.setBounds(250, 370, 450, 30);
        contentPanel.add(addressTextField);
        
        // City
        JLabel city = new JLabel("City:");
        city.setFont(new Font("Arial", Font.PLAIN, 16));
        city.setForeground(new Color(70, 70, 70));
        city.setBounds(30, 420, 200, 30);
        contentPanel.add(city);
        
        cityTextField = new JTextField();
        cityTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        cityTextField.setBounds(250, 420, 450, 30);
        contentPanel.add(cityTextField);
        
        // State
        JLabel state = new JLabel("State:");
        state.setFont(new Font("Arial", Font.PLAIN, 16));
        state.setForeground(new Color(70, 70, 70));
        state.setBounds(30, 470, 200, 30);
        contentPanel.add(state);
        
        stateTextField = new JTextField();
        stateTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        stateTextField.setBounds(250, 470, 450, 30);
        contentPanel.add(stateTextField);

        // Zipcode
        JLabel zipcode = new JLabel("Zipcode:");
        zipcode.setFont(new Font("Arial", Font.PLAIN, 16));
        zipcode.setForeground(new Color(70, 70, 70));
        zipcode.setBounds(30, 520, 200, 30);
        contentPanel.add(zipcode);
        
        zipcodeTextField = new JTextField();
        zipcodeTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        zipcodeTextField.setBounds(250, 520, 450, 30);
        contentPanel.add(zipcodeTextField);
        
        // Next Button
        next = new JButton("NEXT");
        next.setBackground(new Color(0, 102, 204));
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Arial", Font.BOLD, 16));
        next.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        next.setBounds(550, 580, 150, 40);
        next.addActionListener(this);
        contentPanel.add(next);

        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        String formno = "" + random; //long value converting to string
        String name = nameTextField.getText();
        String fatherName = fatherNameTextField.getText();
        String dob = dobTextField.getText();
        String gender = null;
        if (female.isSelected()) {
            gender = "Female";
        } else if (male.isSelected()) {
            gender = "Male";
        }
        
        String email = emailTextField.getText();
        String maritalStatus = null;
        if (Married.isSelected()) {
            maritalStatus = "Married";
        } else if (Unmarried.isSelected()) {
            maritalStatus = "Unmarried";
        } else if (other.isSelected()) {
            maritalStatus = "Other";
        }
        
        String address = addressTextField.getText();
        String city = cityTextField.getText();
        String state = stateTextField.getText();
        String zipcode = zipcodeTextField.getText();
        
        try {
            // Validate required fields
            if (name.equals("")) {
                JOptionPane.showMessageDialog(null, "Name is required");
                return;
            } else if (gender == null) {
                JOptionPane.showMessageDialog(null, "Gender is required");
                return;
            } else if (maritalStatus == null) {
                JOptionPane.showMessageDialog(null, "Marital Status is required");
                return;
            } else if (address.equals("") || city.equals("") || state.equals("") || zipcode.equals("")) {
                JOptionPane.showMessageDialog(null, "All address fields are required");
                return;
            }

            Conn c = new Conn(); //inserting value into SQL
            String query = "insert into Signup values('"+formno+"', '"+name+"', '"+fatherName+"', '"+dob+"', '"+gender+"', '"+email+"', '"+maritalStatus+"', "
                + "'"+address+"', '"+city+"', '"+state+"', '"+zipcode+"')";
            c.s.executeUpdate(query);
            
            // Proceed to next step
            setVisible(false);
            new SignuptwoPage(formno).setVisible(true);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    public static void main(String[] args) {
        new SignUpOnePage();
    }
}