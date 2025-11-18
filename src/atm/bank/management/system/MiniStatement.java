package atm.bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame {

    MiniStatement(String pinnumber) {
        setTitle("Mini Statement");

        setLayout(null);

        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150, 20, 100, 20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 20);
        add(card);

        JLabel mini = new JLabel(); // this will show transactions
        mini.setBounds(20, 140, 360, 400);
        add(mini);

        try {
            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery("SELECT * FROM login WHERE pin = '" + pinnumber + "'");
            if (rs.next()) {
                String cardNumber = rs.getString("cardnumber");
                card.setText("Card Number: " + cardNumber.substring(0, 4) + "XXXXXXXX" + cardNumber.substring(12));
            }

            StringBuilder transactions = new StringBuilder();
            transactions.append("<html>");

            ResultSet rs2 = c.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "'");

            while (rs2.next()) {
                String date = rs2.getString("date");
                String type = rs2.getString("type");
                String amount = rs2.getString("amount");

                transactions.append(date).append("&nbsp;&nbsp;&nbsp;")
                            .append(type).append("&nbsp;&nbsp;&nbsp;")
                            .append("Rs ").append(amount)
                            .append("<br><br>");
            }

            transactions.append("</html>");
            mini.setText(transactions.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }

        setSize(400, 600);
        setLocation(20, 20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement(""); // replace with actual PIN to test
    }
}
