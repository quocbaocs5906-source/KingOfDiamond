package game;

import java.util.Scanner;

import java.util.Map;
import java.util.HashMap;
import strategy.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KING OF DIAMONDS ===");
        System.out.println("10 lives each | Closest to target wins | Everyone else loses 1 life");
        System.out.println("========================\n");

        // Create the game
        Game game = new Game();

        // Add the human player
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        game.addPlayer(new HumanPlayer(name));

        // Add four bots with different strategies
        game.addBot("Bot Random",     new RandomStrategy());
        game.addBot("Bot LevelK",     new LevelKStrategy(2));
        game.addBot("Bot Adaptive",   new AdaptiveStrategy());
        game.addBot("Bot Contrarian", new ContrarianStrategy());

        System.out.println("\nGame on! 5 players.\n");

        // Main game loop
        while (!game.isGameOver()) {
            System.out.println("══════════════════════════════");
            System.out.println("  ROUND " + (game.getCurrentRound() + 1));
            System.out.println("══════════════════════════════");

            // Show lives
            System.out.println("Lives:");
            for (Player p : game.getAlivePlayers()) {
                System.out.println("  " + p.getName() + " : " + p.getLives() + " ❤");
            }

            // Read input
            int humanNumber = -1;
            while (humanNumber < 0 || humanNumber > 100) {
                System.out.print("\nEnter your number (0-100): ");
                if (scanner.hasNextInt()) {
                    humanNumber = scanner.nextInt();
                    if (humanNumber < 0 || humanNumber > 100) {
                        System.out.println("The number must be from 0 to 100!");
                    }
                } else {
                    System.out.println("Please enter a valid number!");
                    scanner.next();
                }
            }
            scanner.nextLine();

            // Play the round
            RoundResult result = game.playRound(humanNumber);

            // Show results
            System.out.println("\n--- RESULTS OF ROUND " + result.getRoundNumber() + " ---");
            System.out.println("Chosen numbers:");
            for (Map.Entry<Player, Integer> entry : result.getChosenNumbers().entrySet()) {
                System.out.println("  " + entry.getKey().getName() + " : " + entry.getValue());
            }
            System.out.printf("Average  : %.2f%n", result.getAverage());
            System.out.printf("Target   : %.2f%n", result.getTargetNumber());
            System.out.println("🏆 Winner: " + (result.getWinner() != null ? result.getWinner().getName() : "No one (duplicate numbers)"));

            System.out.println("Losers (-1 life):");
            for (Player p : result.getLosers()) {
                System.out.println("  " + p.getName() + " → left: " + p.getLives() + " ❤");
            }

            if (!result.getDeadPlayers().isEmpty()) {
                System.out.println("💀 Eliminated:");
                for (Player p : result.getDeadPlayers()) {
                    System.out.println("  " + p.getName());
                }
            }
            System.out.println();
        }

        // End of game
        System.out.println("══════════════════════════════");
        System.out.println("           GAME OVER!");
        System.out.println("══════════════════════════════");
        Player champion = game.getChampion();
        if (champion != null) {
            System.out.println("🎉 Champion: " + champion.getName());
        }

        scanner.close();
    }
}
