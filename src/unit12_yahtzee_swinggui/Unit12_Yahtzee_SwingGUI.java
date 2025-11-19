package unit12_yahtzee_swinggui;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class Unit12_Yahtzee_SwingGUI {

    // ============================================================================
    // STUDENT SECTION: Implement the logic below
    // ============================================================================
    public int threeOfAKind(ArrayList<Integer> dice) {
        int score = 0;
        // STUDENT TODO: Check if at least 3 dice are the same value.
        // If found, score is the total sum of ALL dice. If not, score is 0.

        return score;
    }

    public int fourOfAKind(ArrayList<Integer> dice) {
        int score = 0;
        // STUDENT TODO: Check if at least 4 dice are the same value.
        // If found, score is the total sum of ALL dice. If not, score is 0.

        return score;
    }

    public int fullHouse(ArrayList<Integer> dice) {
        int score = 0;
        // STUDENT TODO: Check for 3 dice of one value AND 2 dice of another value.
        // If found, score is 25. If not, score is 0.

        return score;
    }

    public int smallStraight(ArrayList<Integer> dice) {
        int score = 0;
        // STUDENT TODO: Check for 4 sequential dice (e.g. 1-2-3-4, 2-3-4-5, or 3-4-5-6).
        // If found, score is 30. If not, score is 0.

        return score;
    }

    public int largeStraight(ArrayList<Integer> dice) {
        int score = 0;
        // STUDENT TODO: Check for 5 sequential dice (e.g. 1-2-3-4-5 or 2-3-4-5-6).
        // If found, score is 40. If not, score is 0.

        return score;
    }

    public int yahtzee(ArrayList<Integer> dice) {
        int score = 0;
        // STUDENT TODO: Check if all 5 dice are the same value.
        // If found, score is 50. If not, score is 0.

        return score;
    }

    public int chance(ArrayList<Integer> dice) {
        int score = 0;
        // STUDENT TODO: Sum up all five dice.

        return score;
    }
    
    // Calculates score for Upper Section (1s, 2s, 3s, 4s, 5s, 6s)
    public int category_score(ArrayList<Integer> dice, int category) {
        int score = 0;
        // STUDENT TODO: Sum only the dice that match the given category.
        // Ex: if category is 4, sum only the 4s.

        return score;
    }

    // --- HELPER METHODS (Optional but Recommended) ---
    // Helpful to count how many 1s, 2s, etc. are in the dice list
    public int countValue(ArrayList<Integer> dice, int value) {
        int count = 0;
        // STUDENT TODO: Return the number of times 'value' appears in 'dice'

        return count;
    }

    // Helpful to get the total sum of the dice list
    public int sumDice(ArrayList<Integer> dice) {
        int sum = 0;
        // STUDENT TODO: Return the total sum of all elements in 'dice'

        return sum;
    }

    // ============================================================================
    // FIXED SECTION: Do not modify the code below
    // ============================================================================
    private int getScoreForCategory(String category) {
        switch (category) {
            case "1s":
                return category_score(diceValues, 1);
            case "2s":
                return category_score(diceValues, 2);
            case "3s":
                return category_score(diceValues, 3);
            case "4s":
                return category_score(diceValues, 4);
            case "5s":
                return category_score(diceValues, 5);
            case "6s":
                return category_score(diceValues, 6);
            case "Three of a Kind":
                return threeOfAKind(diceValues);
            case "Four of a Kind":
                return fourOfAKind(diceValues);
            case "Full House":
                return fullHouse(diceValues);
            case "Small Straight":
                return smallStraight(diceValues);
            case "Large Straight":
                return largeStraight(diceValues);
            case "Yahtzee":
                return yahtzee(diceValues);
            case "Chance":
                return chance(diceValues);
            default:
                return 0;
        }
    }

private JFrame frame;
    private JPanel dicePanel, scorePadPanel;
    private JButton rollButton;
    private ArrayList<JButton> diceButtons;
    private ArrayList<Integer> diceValues;
    
    private Map<String, JButton> scoreButtons; 
    private Random random;
    private int rollsLeft; // Tracks re-rolls left (starts at 2 after initial roll)

    private final String[] CATEGORIES = {
        "1s", "2s", "3s", "4s", "5s", "6s",
        "Three of a Kind", "Four of a Kind", "Full House",
        "Small Straight", "Large Straight", "Yahtzee", "Chance"
    };

    public Unit12_Yahtzee_SwingGUI() {
        diceButtons = new ArrayList<>();
        diceValues = new ArrayList<>();
        scoreButtons = new LinkedHashMap<>(); 
        random = new Random();
        
        // Standard Yahtzee: 1 Initial Roll + 2 Re-rolls = 3 Total
        // We roll once immediately below, so we have 2 re-rolls left.
        rollsLeft = 2; 

        // Initial Roll (Roll #1)
        for (int i = 0; i < 5; i++) {
            diceValues.add(random.nextInt(6) + 1);
        }

        createAndShowGUI();
    }

    private void createAndShowGUI() {
        frame = new JFrame("Yahtzee");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // --- Dice Panel ---
        dicePanel = new JPanel();
        dicePanel.setLayout(new GridLayout(1, 5, 10, 10));
        dicePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        for (int i = 0; i < 5; i++) {
            JButton diceButton = createDiceButton(i);
            diceButtons.add(diceButton);
            dicePanel.add(diceButton);
        }
        
        // --- Roll Button ---
        rollButton = new JButton("Re-roll Selected Dice (" + rollsLeft + " rolls left)");
        rollButton.setFont(new Font("Arial", Font.BOLD, 16));
        rollButton.addActionListener(e -> reRollSelectedDice());
        
        // --- Score Pad Panel ---
        scorePadPanel = new JPanel();
        scorePadPanel.setLayout(new GridLayout(13, 1, 5, 5)); 
        scorePadPanel.setBorder(BorderFactory.createTitledBorder("Score Pad - Click to Select"));

        for (String cat : CATEGORIES) {
            JButton catButton = new JButton(cat);
            catButton.addActionListener(e -> scoreCategory(cat, catButton));
            scoreButtons.put(cat, catButton);
            scorePadPanel.add(catButton);
        }

        frame.add(dicePanel, BorderLayout.NORTH);
        frame.add(rollButton, BorderLayout.CENTER);
        frame.add(scorePadPanel, BorderLayout.SOUTH);

        frame.setSize(600, 600); 
        frame.setVisible(true);
    }

    private JButton createDiceButton(int index) {
        JButton button = new JButton(getDiceIcon(diceValues.get(index)));
        button.setFocusPainted(false);
        button.setBackground(Color.WHITE);
        button.addActionListener(e -> toggleDiceSelection(button));
        return button;
    }

    private void toggleDiceSelection(JButton button) {
        if (rollsLeft < 3) { 
            if (button.getBackground() == Color.RED) {
                button.setBackground(Color.WHITE);
            } else {
                button.setBackground(Color.RED);
            }
        }
    }

    private void reRollSelectedDice() {
        if (rollsLeft > 0) {
            for (int i = 0; i < diceButtons.size(); i++) {
                JButton button = diceButtons.get(i);
                
                // We re-roll if the die is selected (RED) 
                // OR if rollsLeft is 3 (which means it's the start of a new turn)
                if (button.getBackground() == Color.RED || rollsLeft == 3) {
                    diceValues.set(i, random.nextInt(6) + 1);
                    button.setIcon(getDiceIcon(diceValues.get(i)));
                    button.setBackground(Color.WHITE);
                }
            }
            rollsLeft--;
            rollButton.setText("Re-roll Selected Dice (" + rollsLeft + " rolls left)");

            if (rollsLeft == 0) {
                rollButton.setEnabled(false);
                rollButton.setText("Select a Score Category");
            }
        }
    }

    private void scoreCategory(String category, JButton button) {
        int score = getScoreForCategory(category);
        button.setText(category + ": " + score);
        button.setEnabled(false);
        button.setBackground(Color.LIGHT_GRAY);
        resetTurn();
    }

    private void resetTurn() {
        // Start new turn: 3 abstract rolls available.
        // We immediately use one to roll all dice, leaving 2 for the user.
        rollsLeft = 3; 
        rollButton.setEnabled(true);
        rollButton.setText("Start Next Turn (Roll Dice)");
        
        for(JButton btn : diceButtons) {
            btn.setBackground(Color.WHITE);
        }
        
        boolean allDone = true;
        int totalScore = 0;
        for(JButton btn : scoreButtons.values()) {
            if(btn.isEnabled()) {
                allDone = false;
            } else {
                try {
                    String text = btn.getText();
                    int val = Integer.parseInt(text.split(": ")[1]);
                    totalScore += val;
                } catch (Exception ex) { }
            }
        }
        
        if(allDone) {
            rollButton.setText("GAME OVER! Total Score: " + totalScore);
            rollButton.setEnabled(false);
            JOptionPane.showMessageDialog(frame, "Game Over! Final Score: " + totalScore);
        } else {
            reRollSelectedDice(); 
        }
    }

    private Icon getDiceIcon(int value) {
        try {
            String imagePath = "/resources/dice" + value + ".png"; 
            return new ImageIcon(getClass().getResource(imagePath));
        } catch (Exception e) {
            return null; 
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(Unit12_Yahtzee_SwingGUI::new);
    }
}
