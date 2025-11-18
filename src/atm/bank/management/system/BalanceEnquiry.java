package atm.bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {

    JButton back;
    String pinnumber;

    BalanceEnquiry(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        // ATM Background Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm1.png"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(0, 0, 900, 900);
        add(image);

        // Back Button
        back = new JButton("Back");
        back.setBounds(355, 510, 150, 30);
        back.addActionListener(this);
        image.add(back);

        // Calculate balance
        int balance = 0;
        try {
            Conn c = new Conn();
            String query = "SELECT * FROM bank WHERE pin = ?";
            PreparedStatement ps = c.c.prepareStatement(query);
            ps.setString(1, pinnumber);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String type = rs.getString("type").trim();
                double amountDouble = Double.parseDouble(rs.getString("amount"));
                int amount = (int) amountDouble;

                if (type.equalsIgnoreCase("Deposit")) {
                    balance += amount;
                } else if (type.equalsIgnoreCase("Withdraw")) {
                    balance -= amount;
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error fetching balance. Please try again.");
            e.printStackTrace();
        }

        // Show balance
        JLabel text = new JLabel("Your Current Account Balance is Rs " + balance);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(200, 330, 500, 40);
        image.add(text);

        // Frame settings
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Transactions(pinnumber).setVisible(true);
    }

    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}
