package atm.bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    
    JButton login, clear, signup;
    JTextField cardTextField;
    JPasswordField pinTextField;
    
    Login() {
        setTitle("AUTOMATED TELLER MACHINE(ATM)");
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(0, 0, 900, 900);
        add(label);
        
        JLabel text = new JLabel("WELCOME TO ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setForeground(Color.WHITE);
        label.add(text);
        text.setBounds(200, 40, 450, 40);
        
        JLabel cardno = new JLabel("Card No :");
        cardno.setFont(new Font("Raleway", Font.BOLD, 28));
        cardno.setForeground(Color.WHITE);
        label.add(cardno);
        cardno.setBounds(125, 150, 375, 30);
        
        cardTextField = new JTextField(15);
        cardTextField.setFont(new Font("Arial", Font.BOLD, 14));
        label.add(cardTextField);
        cardTextField.setBounds(300, 150, 230, 30);
        
        JLabel pin = new JLabel("PIN :");
        pin.setFont(new Font("Raleway", Font.BOLD, 28));
        pin.setForeground(Color.WHITE);
        label.add(pin);
        pin.setBounds(125, 220, 375, 30);
        
        pinTextField = new JPasswordField(15);
        pinTextField.setFont(new Font("Arial", Font.BOLD, 14));
        label.add(pinTextField);
        pinTextField.setBounds(300, 220, 230, 30);
                
        login = new JButton("SIGN IN");
        login.setFont(new Font("Arial", Font.BOLD, 14));
        login.setBounds(300, 300, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        label.add(login);
        
        clear = new JButton("CLEAR");
        clear.setFont(new Font("Arial", Font.BOLD, 14));
        clear.setBounds(430, 300, 100, 30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        label.add(clear);
        
        signup = new JButton("SIGN UP");
        signup.setFont(new Font("Arial", Font.BOLD, 14));
        signup.setBounds(300, 350, 230, 30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        label.add(signup);
        
        login.addActionListener(this);
        clear.addActionListener(this);
        signup.addActionListener(this);
        
        getContentPane().setBackground(Color.WHITE);
        setSize(800, 480);
        setLocation(350, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            String cardno = cardTextField.getText().trim();
            String pinnumber = new String(pinTextField.getPassword()).trim();

            if (cardno.isEmpty() || pinnumber.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter both Card Number and PIN");
                return;
            }

            try {
                Conn conn = new Conn();
                String query = "SELECT * FROM login WHERE cardnumber = ? AND pin = ?";
                PreparedStatement ps = conn.c.prepareStatement(query);
                ps.setString(1, cardno);
                ps.setString(2, pinnumber);

                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
            }
        } else if (ae.getSource() == clear) {
            cardTextField.setText("");
            pinTextField.setText("");
        } else if (ae.getSource() == signup) {
            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
