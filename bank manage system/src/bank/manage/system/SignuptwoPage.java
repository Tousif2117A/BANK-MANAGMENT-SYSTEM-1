package bank.manage.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class SignuptwoPage extends JFrame implements ActionListener {
    JTextField nidTextField, phonenumberTextField, emTextField;
    JButton next;
    long random;
    JRadioButton other, SCyes, SCyesno;
    JComboBox<String> religionselect, categoryselect, incomeselect, qualificationBox, occupationselect;
    String formno;

    public SignuptwoPage(String formnum) {
        this.formno = formnum;
        setTitle("New Account Application - Step 2");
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
        
        JLabel additionalDetail = new JLabel("ADDITIONAL DETAILS", SwingConstants.CENTER);
        additionalDetail.setFont(new Font("Arial", Font.BOLD, 28));
        additionalDetail.setForeground(Color.WHITE);
        additionalDetail.setBounds(0, 20, 850, 40);
        headerPanel.add(additionalDetail);
        
        // Form number (hidden)
        JLabel formnoLable = new JLabel("" + this.formno, SwingConstants.CENTER);
        formnoLable.setFont(new Font("Arial", Font.BOLD, 0));
        formnoLable.setBounds(0, 0, 800, 0);
        add(formnoLable);

        // Main Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBounds(50, 100, 750, 700);
        contentPanel.setLayout(null);
        contentPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        add(contentPanel);

        // Personal Details Section
        JLabel personalDetails = new JLabel("Personal Information");
        personalDetails.setFont(new Font("Arial", Font.BOLD, 18));
        personalDetails.setForeground(new Color(0, 102, 204));
        personalDetails.setBounds(30, 20, 300, 30);
        contentPanel.add(personalDetails);

        // Religion
        JLabel religion = new JLabel("Religion:");
        religion.setFont(new Font("Arial", Font.PLAIN, 16));
        religion.setForeground(new Color(70, 70, 70));
        religion.setBounds(30, 60, 200, 30);
        contentPanel.add(religion);
        
        religionselect = new JComboBox<>(new String[] {"Muslim", "Christian", "Buddhism", "Other"});
        religionselect.setBounds(250, 60, 450, 30);
        religionselect.setBackground(Color.WHITE);
        religionselect.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(religionselect);
        
        // Category
        JLabel category = new JLabel("Category:");
        category.setFont(new Font("Arial", Font.PLAIN, 16));
        category.setForeground(new Color(70, 70, 70));
        category.setBounds(30, 100, 200, 30);
        contentPanel.add(category);
        
        String valcategory[] = {"General", "OBC", "SC", "ST", "Other"};
        categoryselect = new JComboBox(valcategory);
        categoryselect.setBounds(250, 100, 450, 30);
        categoryselect.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(categoryselect);

        // Income
        JLabel income = new JLabel("Income:");
        income.setFont(new Font("Arial", Font.PLAIN, 16));
        income.setForeground(new Color(70, 70, 70));
        income.setBounds(30, 140, 200, 30);
        contentPanel.add(income);
        
        String incomecategory[] = {"Select Income Range", "10,000", "1,00,000", "5,00,000"};
        incomeselect = new JComboBox(incomecategory);
        incomeselect.setBounds(250, 140, 450, 30);
        incomeselect.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(incomeselect);
        
        // Education
        JLabel eduLabel = new JLabel("Education:");
        eduLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        eduLabel.setForeground(new Color(70, 70, 70));
        eduLabel.setBounds(30, 180, 200, 30);
        contentPanel.add(eduLabel);
        
        String[] qualifications = {
            "Select Qualification",
            "High School",
            "Diploma",
            "Bachelor Degree",
            "Master Degree",
            "PhD",
            "Other"
        };
        qualificationBox = new JComboBox<>(qualifications);
        qualificationBox.setBounds(250, 180, 450, 30);
        qualificationBox.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(qualificationBox);

        // Occupation
        JLabel occupation = new JLabel("Occupation:");
        occupation.setFont(new Font("Arial", Font.PLAIN, 16));
        occupation.setForeground(new Color(70, 70, 70));
        occupation.setBounds(30, 220, 200, 30);
        contentPanel.add(occupation);
        
        String valoccupation[] = {"Salaried", "Business", "Self Employed", "Student", "Other"};
        occupationselect = new JComboBox(valoccupation);
        occupationselect.setBounds(250, 220, 450, 30);
        occupationselect.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(occupationselect);

        // Contact Information Section
        JLabel contactDetails = new JLabel("Contact Information");
        contactDetails.setFont(new Font("Arial", Font.BOLD, 18));
        contactDetails.setForeground(new Color(0, 102, 204));
        contactDetails.setBounds(30, 270, 300, 30);
        contentPanel.add(contactDetails);

        // NID
        JLabel nid = new JLabel("NID Number:");
        nid.setFont(new Font("Arial", Font.PLAIN, 16));
        nid.setForeground(new Color(70, 70, 70));
        nid.setBounds(30, 310, 200, 30);
        contentPanel.add(nid);
        
        nidTextField = new JTextField();
        nidTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        nidTextField.setBounds(250, 310, 450, 30);
        contentPanel.add(nidTextField);

        // Phone
        JLabel phonenumber = new JLabel("Phone Number:");
        phonenumber.setFont(new Font("Arial", Font.PLAIN, 16));
        phonenumber.setForeground(new Color(70, 70, 70));
        phonenumber.setBounds(30, 350, 200, 30);
        contentPanel.add(phonenumber);
        
        phonenumberTextField = new JTextField();
        phonenumberTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        phonenumberTextField.setBounds(250, 350, 450, 30);
        contentPanel.add(phonenumberTextField);

        // Senior Citizen
        JLabel seniorcitizen = new JLabel("Senior Citizen:");
        seniorcitizen.setFont(new Font("Arial", Font.PLAIN, 16));
        seniorcitizen.setForeground(new Color(70, 70, 70));
        seniorcitizen.setBounds(30, 390, 200, 30);
        contentPanel.add(seniorcitizen);

        SCyes = new JRadioButton("Yes");
        SCyes.setBounds(250, 390, 100, 30);
        SCyes.setBackground(Color.WHITE);
        SCyes.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(SCyes);
        
        SCyesno = new JRadioButton("No");
        SCyesno.setBounds(350, 390, 100, 30);
        SCyesno.setBackground(Color.WHITE);
        SCyesno.setFont(new Font("Arial", Font.PLAIN, 14));
        contentPanel.add(SCyesno);
        
        ButtonGroup gsc = new ButtonGroup();
        gsc.add(SCyes);
        gsc.add(SCyesno);

        // Emergency Contact
        JLabel em = new JLabel("Emergency Contact:");
        em.setFont(new Font("Arial", Font.PLAIN, 16));
        em.setForeground(new Color(70, 70, 70));
        em.setBounds(30, 430, 200, 30);
        contentPanel.add(em);
        
        emTextField = new JTextField();
        emTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        emTextField.setBounds(250, 430, 450, 30);
        contentPanel.add(emTextField);

        // Next Button
        next = new JButton("NEXT");
        next.setBackground(new Color(0, 102, 204));
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Arial", Font.BOLD, 16));
        next.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        next.setBounds(550, 480, 150, 40);
        next.addActionListener(this);
        contentPanel.add(next);

        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) { 
        String sreligion = (String) religionselect.getSelectedItem();
        String scatagory = (String) categoryselect.getSelectedItem();
        String sincome = (String) incomeselect.getSelectedItem();
        String squalification = (String) qualificationBox.getSelectedItem();
        String soccupation = (String) occupationselect.getSelectedItem();
        String snid = nidTextField.getText();
        String sphonenumber = phonenumberTextField.getText();
        String seniorcitizen = null;
        
        if (SCyes.isSelected()) {
            seniorcitizen = "YES";
        } else if (SCyesno.isSelected()) {
            seniorcitizen = "NO";
        }
        
        String Sem = emTextField.getText();

        try {
            // Validate required fields
            if (sreligion.equals("") || scatagory.equals("") || sincome.equals("Select Income Range") || 
                squalification.equals("Select Qualification") || soccupation.equals("") || 
                snid.equals("") || sphonenumber.equals("") || seniorcitizen == null || Sem.equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all the required fields");
                return;
            }

            Conn c = new Conn(); //inserting value into SQL
            String query = "insert into Signuptwo values('"+formno+"', '"+sreligion+"', '"+scatagory+"',"
                    + " '"+sincome+"', '"+squalification+"', '"+soccupation+"', '"+snid+"', "
                + "'"+sphonenumber+"', '"+seniorcitizen+"', '"+Sem+"')";
            c.s.executeUpdate(query);
            
            // Proceed to next step
            setVisible(false);
            new Signupthree(formno).setVisible(true);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    public static void main(String[] args) {
        new SignuptwoPage("");
    }
}