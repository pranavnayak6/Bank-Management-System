package atm.bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PinChange extends JFrame implements ActionListener {

    JPasswordField pin, repin;
    JButton change, back;
    String pinnumber;

    PinChange(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm1.png"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Change your PIN");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(285, 290, 500, 35);
        image.add(text);

        JLabel pinText = new JLabel("New PIN:");
        pinText.setForeground(Color.WHITE);
        pinText.setFont(new Font("System", Font.BOLD, 16));
        pinText.setBounds(205, 340, 180, 25);
        image.add(pinText);

        pin = new JPasswordField();
        pin.setFont(new Font("Raleway", Font.BOLD, 25));
        pin.setBounds(330, 340, 180, 25);
        image.add(pin);

        JLabel repinText = new JLabel("Re-Enter PIN:");
        repinText.setForeground(Color.WHITE);
        repinText.setFont(new Font("System", Font.BOLD, 16));
        repinText.setBounds(205, 380, 180, 25);
        image.add(repinText);

        repin = new JPasswordField();
        repin.setFont(new Font("Raleway", Font.BOLD, 25));
        repin.setBounds(330, 380, 180, 25);
        image.add(repin);

        change = new JButton("CHANGE");
        change.setBounds(355, 470, 150, 30);
        change.addActionListener(this);
        image.add(change);

        back = new JButton("BACK");
        back.setBounds(355, 510, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == change) {
            String newPin = String.valueOf(pin.getPassword());
            String reenteredPin = String.valueOf(repin.getPassword());

            if (newPin.equals("") || reenteredPin.equals("")) {
                JOptionPane.showMessageDialog(null, "PIN fields cannot be empty");
                return;
            }

            if (!newPin.equals(reenteredPin)) {
                JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                return;
            }

            if (!newPin.matches("\\d{4,}")) {
                JOptionPane.showMessageDialog(null, "PIN must be numeric and at least 4 digits");
                return;
            }

            try {
                Conn conn = new Conn();
                String q1 = "UPDATE bank SET pin = '" + newPin + "' WHERE pin = '" + pinnumber + "'";
                String q2 = "UPDATE login SET pin = '" + newPin + "' WHERE pin = '" + pinnumber + "'";
                String q3 = "UPDATE signupthree SET pin = '" + newPin + "' WHERE pin = '" + pinnumber + "'";

                conn.s.executeUpdate(q1);
                conn.s.executeUpdate(q2);
                conn.s.executeUpdate(q3);

                JOptionPane.showMessageDialog(null, "PIN changed successfully");
                setVisible(false);
                new Transactions(newPin).setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error changing PIN");
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new PinChange("").setVisible(true);
    }
}
