package atm.bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4, l7, l8, l10;
    JRadioButton r1, r2, r3, r4;
    JButton b1, b2;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    String formno;

    SignupThree(String formno) {
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 3");

        setLayout(null);

        l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(280, 40, 400, 40);
        add(l1);

        l2 = new JLabel("Account Type:");
        l2.setFont(new Font("Raleway", Font.BOLD, 18));
        l2.setBounds(100, 140, 200, 30);
        add(l2);

        r1 = new JRadioButton("Saving Account");
        r2 = new JRadioButton("Fixed Deposit Account");
        r3 = new JRadioButton("Current Account");
        r4 = new JRadioButton("Recurring Deposit Account");

        ButtonGroup group = new ButtonGroup();
        group.add(r1);
        group.add(r2);
        group.add(r3);
        group.add(r4);

        r1.setBounds(100, 180, 150, 30);
        r2.setBounds(350, 180, 300, 30);
        r3.setBounds(100, 220, 250, 30);
        r4.setBounds(350, 220, 250, 30);

        add(r1);
        add(r2);
        add(r3);
        add(r4);

        l3 = new JLabel("Card Number: XXXX-XXXX-XXXX-4184");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));
        l3.setBounds(100, 300, 400, 30);
        add(l3);

        l4 = new JLabel("(Your 16-digit Card number)");
        l4.setFont(new Font("Raleway", Font.PLAIN, 12));
        l4.setBounds(100, 330, 200, 20);
        add(l4);

        l7 = new JLabel("PIN: XXXX");
        l7.setFont(new Font("Raleway", Font.BOLD, 18));
        l7.setBounds(100, 370, 200, 30);
        add(l7);

        l8 = new JLabel("(Your 4 digit password)");
        l8.setFont(new Font("Raleway", Font.PLAIN, 12));
        l8.setBounds(100, 400, 200, 20);
        add(l8);

        l10 = new JLabel("Services Required:");
        l10.setFont(new Font("Raleway", Font.BOLD, 18));
        l10.setBounds(100, 450, 200, 30);
        add(l10);

        c1 = new JCheckBox("ATM CARD");
        c2 = new JCheckBox("Internet Banking");
        c3 = new JCheckBox("Mobile Banking");
        c4 = new JCheckBox("EMAIL Alerts");
        c5 = new JCheckBox("Cheque Book");
        c6 = new JCheckBox("E-Statement");
        c7 = new JCheckBox("I hereby declare that the above details are correct.", true);

        c1.setBounds(100, 500, 200, 30);
        c2.setBounds(350, 500, 200, 30);
        c3.setBounds(100, 550, 200, 30);
        c4.setBounds(350, 550, 200, 30);
        c5.setBounds(100, 600, 200, 30);
        c6.setBounds(350, 600, 200, 30);
        c7.setBounds(100, 650, 600, 20);

        add(c1);
        add(c2);
        add(c3);
        add(c4);
        add(c5);
        add(c6);
        add(c7);

        b1 = new JButton("Submit");
        b2 = new JButton("Cancel");

        b1.setBounds(250, 720, 100, 30);
        b2.setBounds(420, 720, 100, 30);

        add(b1);
        add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 850);
        setLocation(500, 120);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            String atype = r1.isSelected() ? "Saving Account" :
                           r2.isSelected() ? "Fixed Deposit Account" :
                           r3.isSelected() ? "Current Account" :
                           r4.isSelected() ? "Recurring Deposit Account" : "";

            // Validate account type selection
            if (atype.equals("")) {
                JOptionPane.showMessageDialog(null, "Please select an account type");
                return;
            }

            // Validate declaration checkbox
            if (!c7.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please confirm the declaration to proceed.");
                return;
            }

            Random ran = new Random();
            String cardno = "" + Math.abs((ran.nextLong() % 90000000L) + 5040936000000000L);
            String pin = "" + (ran.nextInt(9000) + 1000);


            String facility = "";
            if (c1.isSelected()) facility += " ATM Card";
            if (c2.isSelected()) facility += " Internet Banking";
            if (c3.isSelected()) facility += " Mobile Banking";
            if (c4.isSelected()) facility += " EMAIL Alerts";
            if (c5.isSelected()) facility += " Cheque Book";
            if (c6.isSelected()) facility += " E-Statement";

            try {
                Conn c = new Conn();
                String q1 = "INSERT INTO signupthree VALUES ('" + formno + "', '" + atype + "', '" + cardno + "', '" + pin + "', '" + facility + "')";
                String q2 = "INSERT INTO login VALUES ('" + formno + "', '" + cardno + "', '" + pin + "')";
                c.s.executeUpdate(q1);
                c.s.executeUpdate(q2);

                JOptionPane.showMessageDialog(null,
                        "Account Created Successfully\nCard No: " + cardno + "\nPIN: " + pin);

                setVisible(false);
                new Transactions(pin).setVisible(true);
            } catch (Exception ex) {
                System.out.println(ex);
            }
        } else if (ae.getSource() == b2) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new SignupThree("");
    }
}
