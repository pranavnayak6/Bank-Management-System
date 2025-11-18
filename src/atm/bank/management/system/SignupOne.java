package atm.bank.management.system;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.sql.*;

public class SignupOne extends JFrame implements ActionListener {

    long random;
    JLabel formno, personDetails, name, fnameLabel, dob, gender, email, marital, address, city, state, pincode;
    JTextField nameTextField, fnameTextField, emailTextField, addressTextField, cityTextField, stateTextField, pinTextField;
    JRadioButton male, female, married, unmarried, other;
    JButton next;
    JDateChooser dateChooser;

    SignupOne() {
        setTitle("NEW ACCOUNT APPLICATION FORM");
        setSize(850, 800);
        setLocation(500, 120);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);  // Set white background

        random = Math.abs(new Random().nextLong() % 9000L + 1000L);

        formno = new JLabel("APPLICATION FORM NO. " + random);
        formno.setFont(new Font("Raleway", Font.BOLD, 30));
        formno.setBounds(140, 20, 600, 40);
        add(formno);

        personDetails = new JLabel("Page 1: Personal Details");
        personDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        personDetails.setBounds(270, 80, 400, 30);
        add(personDetails);

        Font labelFont = new Font("Raleway", Font.BOLD, 20);

        name = new JLabel("Name:");
        name.setFont(labelFont);
        name.setBounds(100, 140, 200, 30);
        add(name);

        nameTextField = new JTextField();
        nameTextField.setBounds(300, 140, 400, 30);
        add(nameTextField);

        fnameLabel = new JLabel("Father's Name:");
        fnameLabel.setFont(labelFont);
        fnameLabel.setBounds(100, 190, 200, 30);
        add(fnameLabel);

        fnameTextField = new JTextField();
        fnameTextField.setBounds(300, 190, 400, 30);
        add(fnameTextField);

        dob = new JLabel("Date of Birth:");
        dob.setFont(labelFont);
        dob.setBounds(100, 240, 200, 30);
        add(dob);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 240, 400, 30);
        add(dateChooser);

        gender = new JLabel("Gender:");
        gender.setFont(labelFont);
        gender.setBounds(100, 290, 200, 30);
        add(gender);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        male.setBounds(300, 290, 80, 30);
        female.setBounds(400, 290, 100, 30);
        male.setBackground(Color.WHITE);
        female.setBackground(Color.WHITE);
        add(male);
        add(female);
        ButtonGroup groupgender = new ButtonGroup();
        groupgender.add(male);
        groupgender.add(female);

        email = new JLabel("Email Address:");
        email.setFont(labelFont);
        email.setBounds(100, 340, 200, 30);
        add(email);

        emailTextField = new JTextField();
        emailTextField.setBounds(300, 340, 400, 30);
        add(emailTextField);

        marital = new JLabel("Marital Status:");
        marital.setFont(labelFont);
        marital.setBounds(100, 390, 200, 30);
        add(marital);

        married = new JRadioButton("Married");
        unmarried = new JRadioButton("Unmarried");
        other = new JRadioButton("Other");
        married.setBounds(300, 390, 100, 30);
        unmarried.setBounds(410, 390, 120, 30);
        other.setBounds(540, 390, 100, 30);
        married.setBackground(Color.WHITE);
        unmarried.setBackground(Color.WHITE);
        other.setBackground(Color.WHITE);
        add(married);
        add(unmarried);
        add(other);
        ButtonGroup groupstatus = new ButtonGroup();
        groupstatus.add(married);
        groupstatus.add(unmarried);
        groupstatus.add(other);

        address = new JLabel("Address:");
        address.setFont(labelFont);
        address.setBounds(100, 440, 200, 30);
        add(address);

        addressTextField = new JTextField();
        addressTextField.setBounds(300, 440, 400, 30);
        add(addressTextField);

        city = new JLabel("City:");
        city.setFont(labelFont);
        city.setBounds(100, 490, 200, 30);
        add(city);

        cityTextField = new JTextField();
        cityTextField.setBounds(300, 490, 400, 30);
        add(cityTextField);

        pincode = new JLabel("Pin Code:");
        pincode.setFont(labelFont);
        pincode.setBounds(100, 540, 200, 30);
        add(pincode);

        pinTextField = new JTextField();
        pinTextField.setBounds(300, 540, 400, 30);
        add(pinTextField);

        state = new JLabel("State:");
        state.setFont(labelFont);
        state.setBounds(100, 590, 200, 30);
        add(state);

        stateTextField = new JTextField();
        stateTextField.setBounds(300, 590, 400, 30);
        add(stateTextField);

        next = new JButton("Next");
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String formno = "" + random;
        String name = nameTextField.getText().trim();
        String fname = fnameTextField.getText().trim();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText().trim();
        String gender = male.isSelected() ? "Male" : (female.isSelected() ? "Female" : null);
        String email = emailTextField.getText().trim();
        String marital = married.isSelected() ? "Married" : (unmarried.isSelected() ? "Unmarried" : (other.isSelected() ? "Other" : null));
        String address = addressTextField.getText().trim();
        String city = cityTextField.getText().trim();
        String state = stateTextField.getText().trim();
        String pin = pinTextField.getText().trim();

        try {
            if (name.equals("") || dob.equals("") || gender == null || email.equals("") || pin.equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all required fields (Name, DOB, Gender, Email, Pin)");
                return;
            }

            if (!pin.matches("\\d{6}")) {
                JOptionPane.showMessageDialog(null, "Please enter a valid 6-digit Pin Code");
                return;
            }

            String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
            if (!email.matches(emailRegex)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid email address");
                return;
            }

            Conn c = new Conn();
            String query = "INSERT INTO signup (formno, name, father_name, dob, gender, email, marital_status, address, city, pincode, state) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = c.c.prepareStatement(query);
            pstmt.setString(1, formno);
            pstmt.setString(2, name);
            pstmt.setString(3, fname);
            pstmt.setString(4, dob);
            pstmt.setString(5, gender);
            pstmt.setString(6, email);
            pstmt.setString(7, marital);
            pstmt.setString(8, address);
            pstmt.setString(9, city);
            pstmt.setString(10, pin);
            pstmt.setString(11, state);

            pstmt.executeUpdate();

            setVisible(false);
            new SignupTwo(formno).setVisible(true);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error saving data: " + e.getMessage());
        }
    }

    public static void main(String args[]) {
        new SignupOne();
    }
}
