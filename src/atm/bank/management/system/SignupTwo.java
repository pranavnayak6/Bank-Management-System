package atm.bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SignupTwo extends JFrame implements ActionListener {

    JLabel additionalDetails, religionLabel, categoryLabel, incomeLabel, educationLabel, qualificationLabel, occupationLabel;
    JLabel panLabel, aadharLabel, seniorCitizenLabel, existingAccountLabel;
    JTextField pan, aadhar;
    JRadioButton syes, sno, eyes, eno;
    JButton next;
    JComboBox<String> religion, category, income, education, occupation;
    String formno;

    SignupTwo(String formno) {
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        setLayout(null);

        additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 600, 30);
        add(additionalDetails);

        Font labelFont = new Font("Raleway", Font.BOLD, 20);

        religionLabel = new JLabel("Religion:");
        religionLabel.setFont(labelFont);
        religionLabel.setBounds(100, 140, 200, 30);
        add(religionLabel);

        String[] valReligion = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        religion = new JComboBox<>(valReligion);
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);

        categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(labelFont);
        categoryLabel.setBounds(100, 190, 200, 30);
        add(categoryLabel);

        String[] valCategory = {"General", "OBC", "SC", "ST", "Other"};
        category = new JComboBox<>(valCategory);
        category.setBounds(300, 190, 400, 30);
        category.setBackground(Color.WHITE);
        add(category);

        incomeLabel = new JLabel("Income:");
        incomeLabel.setFont(labelFont);
        incomeLabel.setBounds(100, 240, 200, 30);
        add(incomeLabel);

        String[] incomeCategory = {"Null", "< 1,50,000", "< 2,50,000", "< 5,00,000", "Upto 10,00,000"};
        income = new JComboBox<>(incomeCategory);
        income.setBounds(300, 240, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);

        educationLabel = new JLabel("Educational");
        educationLabel.setFont(labelFont);
        educationLabel.setBounds(100, 290, 200, 30);
        add(educationLabel);

        qualificationLabel = new JLabel("Qualification:");
        qualificationLabel.setFont(labelFont);
        qualificationLabel.setBounds(100, 315, 200, 30);
        add(qualificationLabel);

        String[] educationValues = {"Non-Graduation", "Graduate", "Post-Graduation", "Doctorate", "Other"};
        education = new JComboBox<>(educationValues);
        education.setBounds(300, 315, 400, 30);
        education.setBackground(Color.WHITE);
        add(education);

        occupationLabel = new JLabel("Occupation:");
        occupationLabel.setFont(labelFont);
        occupationLabel.setBounds(100, 390, 200, 30);
        add(occupationLabel);

        String[] occupationValues = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
        occupation = new JComboBox<>(occupationValues);
        occupation.setBounds(300, 390, 400, 30);
        occupation.setBackground(Color.WHITE);
        add(occupation);

        panLabel = new JLabel("PAN Number:");
        panLabel.setFont(labelFont);
        panLabel.setBounds(100, 440, 200, 30);
        add(panLabel);

        pan = new JTextField();
        pan.setBounds(300, 440, 400, 30);
        add(pan);

        aadharLabel = new JLabel("Aadhar Number:");
        aadharLabel.setFont(labelFont);
        aadharLabel.setBounds(100, 490, 200, 30);
        add(aadharLabel);

        aadhar = new JTextField();
        aadhar.setBounds(300, 490, 400, 30);
        add(aadhar);

        seniorCitizenLabel = new JLabel("Senior Citizen:");
        seniorCitizenLabel.setFont(labelFont);
        seniorCitizenLabel.setBounds(100, 540, 200, 30);
        add(seniorCitizenLabel);

        syes = new JRadioButton("Yes");
        syes.setBounds(300, 540, 100, 30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno = new JRadioButton("No");
        sno.setBounds(450, 540, 100, 30);
        sno.setBackground(Color.WHITE);
        add(sno);

        ButtonGroup groupstatus = new ButtonGroup();
        groupstatus.add(syes);
        groupstatus.add(sno);

        existingAccountLabel = new JLabel("Existing Account:");
        existingAccountLabel.setFont(labelFont);
        existingAccountLabel.setBounds(100, 590, 200, 30);
        add(existingAccountLabel);

        eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 590, 100, 30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setBounds(450, 590, 100, 30);
        eno.setBackground(Color.WHITE);
        add(eno);

        ButtonGroup egroupstatus = new ButtonGroup();
        egroupstatus.add(eyes);
        egroupstatus.add(eno);

        next = new JButton("Next");
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 800);
        setLocation(500, 120);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String sreligion = (String) religion.getSelectedItem();
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) income.getSelectedItem();
        String seducation = (String) education.getSelectedItem();
        String soccupation = (String) occupation.getSelectedItem();
        String seniorcitizen = syes.isSelected() ? "Yes" : "No";
        String existingaccount = eyes.isSelected() ? "Yes" : "No";
        String span = pan.getText().trim();
        String saadhar = aadhar.getText().trim();

        // Basic validation
        if (span.isEmpty() || saadhar.isEmpty()) {
            JOptionPane.showMessageDialog(null, "PAN and Aadhar cannot be empty");
            return;
        }

        if (!span.matches("[A-Z]{5}[0-9]{4}[A-Z]")) {
            JOptionPane.showMessageDialog(null, "Invalid PAN format. Example: ABCDE1234F");
            return;
        }

        if (!saadhar.matches("\\d{12}")) {
            JOptionPane.showMessageDialog(null, "Invalid Aadhar. Must be 12 digits.");
            return;
        }

        try {
            Conn c = new Conn();
            String query = "INSERT INTO signuptwo (formno, religion, category, income, education, occupation, pan, aadhar, seniorcitizen, existingaccount) " +
                           "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = c.c.prepareStatement(query);
            pstmt.setString(1, formno);
            pstmt.setString(2, sreligion);
            pstmt.setString(3, scategory);
            pstmt.setString(4, sincome);
            pstmt.setString(5, seducation);
            pstmt.setString(6, soccupation);
            pstmt.setString(7, span);
            pstmt.setString(8, saadhar);
            pstmt.setString(9, seniorcitizen);
            pstmt.setString(10, existingaccount);

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Details Saved Successfully!");
            setVisible(false);
            new SignupThree(formno).setVisible(true);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignupTwo("");
    }
}
