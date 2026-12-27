package gui;

import java.awt.Color;
import java.awt.Font;
import javax.swing.GroupLayout;
import javax.swing.JFrame;
import javax.swing.JTextPane;
import javax.swing.WindowConstants;

public class DamageScreen extends JFrame {

    public DamageScreen(String message) {
        // JTextPane renders HTML without wrapping issues
        JTextPane txtAlert = new JTextPane();
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
        // Borderless transition screen
        this.setUndecorated(true);
        this.getContentPane().setBackground(new Color(20, 5, 5)); // Dark red background

        // Read-only, transparent HTML pane
        txtAlert.setContentType("text/html");
        txtAlert.setEditable(false);
        txtAlert.setOpaque(false);
        txtAlert.setBackground(new Color(0, 0, 0, 0));
        txtAlert.setText(message);

        // GroupLayout sizes the window to fit the text
        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45) // Left padding
                .addComponent(txtAlert, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) 
                .addGap(45, 45, 45) // Right padding
            )
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35) // Top padding
                .addComponent(txtAlert, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(35, 35, 35) // Bottom padding
            )
        );

        this.pack();
        this.setLocationRelativeTo(null); // Center on screen
    }
}