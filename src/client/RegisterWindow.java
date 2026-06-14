package client;

import javax.swing.*;
import java.awt.*;

public class RegisterWindow extends JFrame {

    public interface RegisterCallback {
        void onRegister(String username, String password);
    }

    public RegisterWindow(RegisterCallback cb) {
        setTitle("Register");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField(15);

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField(15);

        JLabel confLabel = new JLabel("Confirm:");
        JPasswordField confField = new JPasswordField(15);

        JButton regBtn = new JButton("Create Account");

        gbc.gridx = 0; gbc.gridy = 0;
        add(userLabel, gbc);
        gbc.gridx = 1;
        add(userField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(passLabel, gbc);
        gbc.gridx = 1;
        add(passField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(confLabel, gbc);
        gbc.gridx = 1;
        add(confField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(regBtn, gbc);

        regBtn.addActionListener(e -> {
            String u = userField.getText().trim();
            String p = new String(passField.getPassword()).trim();
            String c = new String(confField.getPassword()).trim();

            if (u.isEmpty() || p.isEmpty() || c.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required");
                return;
            }

            if (!p.equals(c)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match");
                return;
            }

            cb.onRegister(u, p);
        });
    }
}
