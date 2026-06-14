package client;

import javax.swing.*;
import java.awt.*;
import java.util.function.BiConsumer;

public class LoginWindow extends JFrame {

    public LoginWindow(BiConsumer<String, String> onLogin) {
        setTitle("Login");
        setSize(350, 230);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField(15);
        userPanel.add(userLabel);
        userPanel.add(userField);

        
        JPanel passPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField(15);
        passPanel.add(passLabel);
        passPanel.add(passField);

        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        buttonPanel.add(loginBtn);
        buttonPanel.add(registerBtn);

        loginBtn.addActionListener(e -> {
            String u = userField.getText().trim();
            String p = new String(passField.getPassword()).trim();
            if (!u.isEmpty() && !p.isEmpty()) {
                onLogin.accept(u, p);
            }
        });

        registerBtn.addActionListener(e -> {
            String u = userField.getText().trim();
            String p = new String(passField.getPassword()).trim();

            if (u.isEmpty() || p.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter username & password first.");
                return;
            }

            
            onLogin.accept("/register " + u, p);
        });

        panel.add(userPanel);
        panel.add(passPanel);
        panel.add(buttonPanel);

        add(panel);
    }
}
