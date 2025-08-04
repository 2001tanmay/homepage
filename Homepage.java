package task4;

import javax.swing.*;

public class Homepage extends JFrame {
    public Homepage() {
        initComponents();
    }

    private void initComponents() {
        JLabel titleLabel = new JLabel("Welcome to the Homepage", SwingConstants.CENTER);
        titleLabel.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));

        JLabel userGreeting = new JLabel("Hello, User!", SwingConstants.CENTER);

        JButton viewProfileButton = new JButton("View Profile");
        JButton settingsButton = new JButton("Settings");
        JButton logoutButton = new JButton("Logout");

        logoutButton.addActionListener(evt -> logoutButtonActionPerformed());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(userGreeting);
        panel.add(Box.createVerticalStrut(20));
        panel.add(viewProfileButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(settingsButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(logoutButton);

        add(panel);
        setTitle("Homepage");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
    }

    private void logoutButtonActionPerformed() {
        this.dispose();
        new LoginForm().setVisible(true);  // You must implement LoginForm separately
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Homepage().setVisible(true));
    }
}