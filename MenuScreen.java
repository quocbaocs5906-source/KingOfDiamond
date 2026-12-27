package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuScreen extends JFrame {
    
    private JComboBox<String> boxBot1, boxBot2, boxBot3, boxBot4;
    private String[] strategies = {"Random", "Adaptive", "Copycat", "Contrarian", "Nash", "LevelK-1", "LevelK-2", "LevelK-3"};

    public MenuScreen() {
        setTitle("King of Diamonds - Main Menu");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setLayout(new BorderLayout());

        // --- TITLE ---
        JLabel titleLabel = new JLabel("Menu Game", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 28));
        titleLabel.setForeground(new Color(225, 29, 72));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(titleLabel, BorderLayout.NORTH);

        // --- BOT SELECTION (CENTER) ---
        JPanel centerPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        centerPanel.add(new JLabel("Select Bot 1:"));
        boxBot1 = new JComboBox<>(strategies);
        boxBot1.setSelectedItem("Adaptive");
        centerPanel.add(boxBot1);

        centerPanel.add(new JLabel("Select Bot 2:"));
        boxBot2 = new JComboBox<>(strategies);
        boxBot2.setSelectedItem("Random");
        centerPanel.add(boxBot2);

        centerPanel.add(new JLabel("Select Bot 3:"));
        boxBot3 = new JComboBox<>(strategies);
        boxBot3.setSelectedItem("LevelK-2");
        centerPanel.add(boxBot3);

        centerPanel.add(new JLabel("Select Bot 4:"));
        boxBot4 = new JComboBox<>(strategies);
        boxBot4.setSelectedItem("Contrarian");
        centerPanel.add(boxBot4);

        add(centerPanel, BorderLayout.CENTER);

        // --- BUTTONS (SOUTH) ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JButton btnRules = new JButton("Rules");
        btnRules.addActionListener(e -> showRules());

        JButton btnStart = new JButton("START GAME");
        btnStart.setFont(new Font("Arial", Font.BOLD, 14));
        btnStart.setBackground(new Color(225, 29, 72));
        btnStart.setForeground(Color.WHITE);
        
        btnStart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 1. Read the selections
                String b1 = (String) boxBot1.getSelectedItem();
                String b2 = (String) boxBot2.getSelectedItem();
                String b3 = (String) boxBot3.getSelectedItem();
                String b4 = (String) boxBot4.getSelectedItem();

                // 2. Open MainScreen with the chosen bots
                MainScreen gameScreen = new MainScreen(b1, b2, b3, b4);
                gameScreen.setLocationRelativeTo(null);
                gameScreen.setVisible(true);

                // 3. Close the menu
                dispose();
            }
        });

        bottomPanel.add(btnRules);
        bottomPanel.add(btnStart);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void showRules() {
        String rules = "KING OF DIAMONDS RULES:\n\n"
                + "1. Each player starts with 10 lives.\n"
                + "2. Each round, choose a number from 0 to 100.\n"
                + "3. The system calculates the average of all numbers.\n"
                + "4. Target = Average x 0.8.\n"
                + "5. The number closest to the target wins the round.\n"
                + "6. All losers lose 1 life. At 0 lives you are eliminated.\n"
                + "7. THE LAST SURVIVOR IS THE CHAMPION!\n\n"
                + "(Duplicate Rule: numbers chosen by two or more players cannot win.\n"
                + "If no unique number remains, nobody wins and everyone loses a life!)";
        
        JOptionPane.showMessageDialog(this, rules, "Rules", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        // Start the UI
        SwingUtilities.invokeLater(() -> {
            new MenuScreen().setVisible(true);
        });
    }
}