/*try {
    com.formdev.flatlaf.FlatDarkLaf.setup(); // Enable the dark theme
} catch( Exception ex ) {
    System.err.println( "Failed to initialize LaF" );
}

 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

/**
 *
 * @author ACER
 */
public class MainScreen extends javax.swing.JFrame {
    private game.Game game;
    /**
     * Creates new form MainScreen
     */
    // Bot names shown in the UI
    private String nameBot1, nameBot2, nameBot3, nameBot4;

    // Constructor receives the four strategies from the menu
    public MainScreen(String bot1Type, String bot2Type, String bot3Type, String bot4Type) {
        initComponents();
        game = new game.Game();
        
        // 1. Add the human player
        game.addPlayer(new game.HumanPlayer("You (Player)"));
        
        // 2. Add four bots chosen in the menu
        nameBot1 = "Bot 1 (" + bot1Type + ")";
        nameBot2 = "Bot 2 (" + bot2Type + ")";
        nameBot3 = "Bot 3 (" + bot3Type + ")";
        nameBot4 = "Bot 4 (" + bot4Type + ")";

        game.addBot(nameBot1, getStrategyFromName(bot1Type));
        game.addBot(nameBot2, getStrategyFromName(bot2Type));
        game.addBot(nameBot3, getStrategyFromName(bot3Type));
        game.addBot(nameBot4, getStrategyFromName(bot4Type));

        // 3. Show initial lives
        lblPlayerScore.setText("You (Player) : 10 HP");
        lblBot1Score.setText(nameBot1 + " : 10 HP");
        lblBot2Score.setText(nameBot2 + " : 10 HP");
        lblBot3Score.setText(nameBot3 + " : 10 HP");
        lblBot4Score.setText(nameBot4 + " : 10 HP");
        
        // 4. Welcome message
        txtLog.setText("=== KING OF DIAMONDS ===\n");
        txtLog.append("10 lives each | Closest to target wins | Everyone else loses 1 life\n");
        txtLog.append("═══════════════════════════════════════\n");
        txtLog.append("Game on! Your opponents are ready.\n\n");
        
        txtLog.setEditable(false);      
        txtInput.requestFocusInWindow();
        
        // ==========================================
        // "KING OF DIAMONDS" DARK MODE
        // ==========================================
        // 1. Window background
        this.getContentPane().setBackground(new java.awt.Color(20, 20, 25));

        // 2. Title color (crimson)
        jLabel1.setForeground(new java.awt.Color(220, 20, 60)); // Crimson Red
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        // 3. Referee log area
        txtLog.setBackground(new java.awt.Color(10, 15, 20)); // Deep dark background
        txtLog.setForeground(new java.awt.Color(0, 255, 255)); // Cyan text
        txtLog.setFont(new java.awt.Font("Consolas", java.awt.Font.BOLD, 14)); // Font code hacker
        // Glowing border
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 150, 150), 2));

        // 4. Player label colors and fonts
        java.awt.Color playerColor = new java.awt.Color(220, 220, 220);
        java.awt.Font playerFont = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13);
        
        lblPlayerScore.setForeground(new java.awt.Color(255, 215, 0)); // Gold highlights the human player
        lblBot1Score.setForeground(playerColor);
        lblBot2Score.setForeground(playerColor);
        lblBot3Score.setForeground(playerColor);
        lblBot4Score.setForeground(playerColor);

        lblPlayerScore.setFont(playerFont);
        lblBot1Score.setFont(playerFont);
        lblBot2Score.setFont(playerFont);
        lblBot3Score.setFont(playerFont);
        lblBot4Score.setFont(playerFont);

        // 5. Number input style
        txtInput.setBackground(new java.awt.Color(30, 30, 40));
        txtInput.setForeground(new java.awt.Color(0, 255, 0)); // Green input text
        txtInput.setFont(new java.awt.Font("Consolas", java.awt.Font.BOLD, 16));
        txtInput.setHorizontalAlignment(javax.swing.JTextField.CENTER); // Center the number
        txtInput.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(100, 100, 100), 1));
        setSize(1000, 650);
        setLocationRelativeTo(null);
        txtLog.setFont(new java.awt.Font("Consolas", java.awt.Font.BOLD, 16));
        javax.swing.JButton btnMenu = new javax.swing.JButton("Main Menu");
        btnMenu.setFocusable(false);
        btnMenu.addActionListener(e -> confirmExit());
        javax.swing.JMenuBar bar = new javax.swing.JMenuBar();
        bar.add(btnMenu);
        setJMenuBar(bar);
        jLabel1.setText("Kings of Diamonds");
        setTitle("King of Diamonds");
    }

    // Map a dropdown name to a strategy object
    private strategy.Strategy getStrategyFromName(String type) {
        switch (type) {
            case "Random": return new strategy.RandomStrategy();
            case "Adaptive": return new strategy.AdaptiveStrategy();
            case "Copycat": return new strategy.CopycatStrategy();
            case "Contrarian": return new strategy.ContrarianStrategy();
            case "Nash": return new strategy.NashStrategy();
            case "LevelK-1": return new strategy.LevelKStrategy(1);
            case "LevelK-2": return new strategy.LevelKStrategy(2);
            case "LevelK-3": return new strategy.LevelKStrategy(3);
            default: return new strategy.RandomStrategy();
        }
    }
    
    private javax.swing.Timer autoTimer;

private void confirmExit() {
    boolean wasRunning = autoTimer != null && autoTimer.isRunning();
    if (wasRunning) autoTimer.stop();

    int choice = javax.swing.JOptionPane.showConfirmDialog(this,
            "Quit this game and return to the main menu?", "Main Menu",
            javax.swing.JOptionPane.YES_NO_OPTION);

    if (choice == javax.swing.JOptionPane.YES_OPTION) {
        new MenuScreen().setVisible(true);
        dispose();
    } else if (wasRunning) {
        autoTimer.start();
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lblPlayerScore = new javax.swing.JLabel();
        lblBot1Score = new javax.swing.JLabel();
        lblBot2Score = new javax.swing.JLabel();
        lblBot3Score = new javax.swing.JLabel();
        lblBot4Score = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtLog = new javax.swing.JTextArea();
        txtInput = new javax.swing.JTextField();
        btnSubmit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(225, 29, 72));
        jLabel1.setText("Main Screen");

        lblPlayerScore.setText("You (Player) :");

        lblBot1Score.setText("Bot (Adaptive): ");

        lblBot2Score.setText("Bot (Random):");

        lblBot3Score.setText("Bot (Level K):");

        lblBot4Score.setText("Bot (Contrarian):");

        txtLog.setColumns(20);
        txtLog.setRows(5);
        jScrollPane1.setViewportView(txtLog);

        btnSubmit.setText("Confirm");
        btnSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtInput, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnSubmit))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(lblBot1Score, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblPlayerScore, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblBot3Score, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblBot2Score, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblBot4Score, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 427, Short.MAX_VALUE))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblPlayerScore)
                        .addGap(18, 18, 18)
                        .addComponent(lblBot1Score)
                        .addGap(18, 18, 18)
                        .addComponent(lblBot2Score)
                        .addGap(20, 20, 20)
                        .addComponent(lblBot3Score)
                        .addGap(18, 18, 18)
                        .addComponent(lblBot4Score)
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSubmit))
                        .addGap(0, 95, Short.MAX_VALUE))
                    .addComponent(jScrollPane1))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
        // TODO add your handling code here:
    String input = txtInput.getText().trim();
    if (game.isGameOver()) {
    backToMenu();
    return;
}

    try {
        // 2. Check whether the game is already over
        if (game.isGameOver()) {
            game.Player champion = game.getChampion();
            String msg = (champion != null) ? "Game over! The champion is: " + champion.getName() : "Game over!";
            javax.swing.JOptionPane.showMessageDialog(this, msg, "Notice", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // 3. Parse the number
        int playerNumber = Integer.parseInt(input);

        // 4. Validate range 0-100
        if (playerNumber < 0 || playerNumber > 100) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Please enter a number from 0 to 100!", 
                "Invalid move", 
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 5. Play the round
        game.RoundResult result = game.playRound(playerNumber); 

        // 6. Write results to the log
        txtLog.append("═══════════════════════════════════════\n");
        txtLog.append("  ROUND " + result.getRoundNumber() + "\n");
        txtLog.append("═══════════════════════════════════════\n");
        
        txtLog.append("Chosen numbers:\n");
        for (java.util.Map.Entry<game.Player, Integer> entry : result.getChosenNumbers().entrySet()) {
            txtLog.append("  + " + entry.getKey().getName() + " : " + entry.getValue() + "\n");
        }
        
        txtLog.append(String.format("=> Average: %.2f%n", result.getAverage()));
        txtLog.append(String.format("=> Target (Average x 0.8): %.2f%n", result.getTargetNumber()));
        txtLog.append("🏆 Round winner: " + (result.getWinner() != null ? result.getWinner().getName() : "No one (duplicate numbers)") + "\n\n");

        // === Damage transition ===
        // Show the damage screen
        showDamageTransition(result, new Runnable() {
            @Override
            public void run() {
                // Runs after the 2-second screen closes
                if (!result.getDeadPlayers().isEmpty()) {
                    txtLog.append("--- ELIMINATED ---:\n");
                    for (game.Player p : result.getDeadPlayers()) {
                        txtLog.append("  [X] " + p.getName() + " has no lives left!\n");
                    }
                }
                txtLog.append("\n");

                // Update lives
                updateLabels();

                // Is the human player still alive?
                boolean isPlayerAlive = false;
                for (game.Player p : game.getAlivePlayers()) {
                    if (p.getName().equals("You (Player)")) {
                        isPlayerAlive = true;
                        break;
                    }
                }

                // If eliminated, auto-play the remaining rounds
                if (!isPlayerAlive && !game.isGameOver()) {
                    txtLog.append("[X]️ YOU HAVE BEEN ELIMINATED! Starting auto-play...\n\n");
                    txtInput.setEnabled(false);
                    btnSubmit.setEnabled(false);

                    // 3500 ms: 2 s damage screen + 1.5 s pause
                    javax.swing.Timer autoGameTimer = new javax.swing.Timer(3500, null);
                    autoGameTimer.addActionListener(new java.awt.event.ActionListener() {
                        @Override
                        public void actionPerformed(java.awt.event.ActionEvent e) {
                            if (game.isGameOver()) {
                                autoGameTimer.stop();
                                handleGameOver();
                                return;
                            }

                            game.RoundResult autoResult = game.playRound(0);
                            
                            // Show damage screen during auto-play
                            showDamageTransition(autoResult, new Runnable() {
                                @Override
                                public void run() {
                                    txtLog.append("═══════════════════════════════════════\n");
                                    txtLog.append("   ROUND " + autoResult.getRoundNumber() + " (AUTO)\n");
                                    txtLog.append("═══════════════════════════════════════\n");
                                    txtLog.append(String.format("=> Average: %.2f | Target: %.2f%n", autoResult.getAverage(), autoResult.getTargetNumber()));
                                    txtLog.append("🏆 Round winner: " + (autoResult.getWinner() != null ? autoResult.getWinner().getName() : "No one (duplicate numbers)") + "\n");

                                    if (!autoResult.getDeadPlayers().isEmpty()) {
                                        for (game.Player p : autoResult.getDeadPlayers()) {
                                            txtLog.append("[X] [OUT] " + p.getName() + " has no lives left!\n");
                                        }
                                    }
                                    txtLog.append("\n");
                                    txtLog.setCaretPosition(txtLog.getDocument().getLength());
                                    updateLabels();
                                    
                                    if (game.isGameOver()) {
                                        handleGameOver();
                                    }
                                }
                            });
                        }
                    });
                    autoTimer = autoGameTimer;
                    autoGameTimer.start();
                }

                // Handle game over
                if (game.isGameOver()) {
                    handleGameOver();
                } else if (isPlayerAlive) {
                    txtInput.setText("");
                    txtInput.requestFocus();
                }
            }
        });
        // === End of damage transition ===

    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this, 
            "Error! You must enter a whole number.", 
            "Invalid format", 
            javax.swing.JOptionPane.ERROR_MESSAGE);
        txtInput.setText("");
    }
    }
    // Freeze the main window and show the damage screen
private void showDamageTransition(game.RoundResult result, Runnable onTransitionEnd) {
    // 1. Build the HTML table of messages
    StringBuilder loserMsg = new StringBuilder();
    loserMsg.append("<html><div style='text-align: center;'>");
    loserMsg.append("<font size='5' color='#FF3232'><b>💥 END OF ROUND " + result.getRoundNumber() + " 💥</b></font><br><br>");
    
    // Centered table with left-aligned rows
    loserMsg.append("<table style='margin: 0 auto; text-align: left; font-family: Consolas; font-size: 14px; color: #FF3232;'>");
    
    if (result.getLosers().isEmpty()) {
        loserMsg.append("<tr><td style='white-space: nowrap;'><font color='#FFA500'>• No one lost a life!</font></td></tr>");
    } else {
        for (game.Player p : result.getLosers()) {
            // nowrap keeps each message on one line
            loserMsg.append("<tr><td style='padding-bottom: 8px; white-space: nowrap;'>")
                    .append("• ").append(p.getName())
                    .append(" LOSES 1 HP! (").append(p.getLives()).append(" HP left)")
                    .append("</td></tr>");
        }
    }
    
    loserMsg.append("</table></div></html>");

    // 2. Disable the main window
    this.setEnabled(false);

    // 3. Show the damage screen
    ui.DamageScreen dmgScreen = new ui.DamageScreen(loserMsg.toString());
    dmgScreen.setVisible(true);

    // 4. Close it after 2 seconds
    javax.swing.Timer delayTimer = new javax.swing.Timer(2000, null);
    delayTimer.addActionListener(new java.awt.event.ActionListener() {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            delayTimer.stop();
            dmgScreen.dispose(); 
            MainScreen.this.setEnabled(true); 
            MainScreen.this.toFront(); 
            
            if (onTransitionEnd != null) {
                onTransitionEnd.run();
            }
        }
    });
    delayTimer.start();
}

// String builder helper
private StringBuilder addComponentName(StringBuilder sb, String name) {
    return sb.append(name);
}
// Handle the end of the game
private boolean gameOverShown = false;

private void handleGameOver() {
    game.Player champion = game.getChampion();
    if (gameOverShown) return;
    gameOverShown = true;

    String result = (champion != null) ? champion.getName() + " has won the game!" : "No survivors!";
    txtLog.append("=== GAME OVER ===\n" + result + "\n");
    txtInput.setEnabled(false);
    btnSubmit.setText("Main Menu");
    btnSubmit.setEnabled(true);

    Object[] options = {"Play Again", "View Log"};
    int choice = javax.swing.JOptionPane.showOptionDialog(this, result, "GAME OVER",
            javax.swing.JOptionPane.YES_NO_OPTION, javax.swing.JOptionPane.INFORMATION_MESSAGE,
            null, options, options[0]);
    if (choice == 0) backToMenu();
}

private void backToMenu() {
    new MenuScreen().setVisible(true);
    dispose();
}


// Refresh the player labels
private void updateLabels() {
    // Show [DEAD] [X] for eliminated players
    String playerStr = "You (Player) : [DEAD] [X]";
    String bot1Str = nameBot1 + " : [DEAD] [X]";
    String bot2Str = nameBot2 + " : [DEAD] [X]";
    String bot3Str = nameBot3 + " : [DEAD] [X]";
    String bot4Str = nameBot4 + " : [DEAD] [X]";

    for (game.Player p : game.getAlivePlayers()) {
        if (p.getName().equals("You (Player)")) {
            playerStr = "You (Player) : " + p.getLives() + " HP";
        } else if (p.getName().equals(nameBot1)) {
            bot1Str = nameBot1 + " : " + p.getLives() + " HP";
        } else if (p.getName().equals(nameBot2)) {
            bot2Str = nameBot2 + " : " + p.getLives() + " HP";
        } else if (p.getName().equals(nameBot3)) {
            bot3Str = nameBot3 + " : " + p.getLives() + " HP";
        } else if (p.getName().equals(nameBot4)) {
            bot4Str = nameBot4 + " : " + p.getLives() + " HP";
        }
    }

    lblPlayerScore.setText(playerStr);
    lblBot1Score.setText(bot1Str);
    lblBot2Score.setText(bot2Str);
    lblBot3Score.setText(bot3Str);
    lblBot4Score.setText(bot4Str);



     
    }//GEN-LAST:event_btnSubmitActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // Set up the FlatLaf dark theme
        try {
            com.formdev.flatlaf.FlatDarkLaf.setup();
        } catch( Exception ex ) {
            System.err.println( "Failed to initialize LaF" );
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Default strategies when run directly
                new MainScreen("Adaptive", "Random", "LevelK-2", "Contrarian").setVisible(true); 
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSubmit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBot1Score;
    private javax.swing.JLabel lblBot2Score;
    private javax.swing.JLabel lblBot3Score;
    private javax.swing.JLabel lblBot4Score;
    private javax.swing.JLabel lblPlayerScore;
    private javax.swing.JTextField txtInput;
    private javax.swing.JTextArea txtLog;
    // End of variables declaration//GEN-END:variables
}
