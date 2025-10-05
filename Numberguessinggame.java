import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessingGameGUI extends JFrame {
    private int numberToGuess;
    private int attempts;
    private JTextField guessField;
    private JLabel feedbackLabel;

    public NumberGuessingGameGUI() {
        // Setup window
        setTitle("Number Guessing Game");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Initialize game variables
        Random random = new Random();
        numberToGuess = random.nextInt(100) + 1;
        attempts = 0;

        // Top label
        JLabel titleLabel = new JLabel("Guess a number between 1 and 100", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel, BorderLayout.NORTH);

        // Center panel with input and button
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new FlowLayout());

        guessField = new JTextField(10);
        JButton guessButton = new JButton("Guess");

        centerPanel.add(new JLabel("Your Guess:"));
        centerPanel.add(guessField);
        centerPanel.add(guessButton);

        add(centerPanel, BorderLayout.CENTER);

        // Feedback label
        feedbackLabel = new JLabel(" ", JLabel.CENTER);
        add(feedbackLabel, BorderLayout.SOUTH);

        // Button Action
        guessButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkGuess();
            }
        });

        // Enter key triggers guess
        guessField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkGuess();
            }
        });
    }

    private void checkGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText());
            attempts++;

            if (guess < numberToGuess) {
                feedbackLabel.setText("Too low! Try again.");
            } else if (guess > numberToGuess) {
                feedbackLabel.setText("Too high! Try again.");
            } else {
                feedbackLabel.setText("Correct! You guessed in " + attempts + " tries.");
                int playAgain = JOptionPane.showConfirmDialog(this, "Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
                if (playAgain == JOptionPane.YES_OPTION) {
                    resetGame();
                } else {
                    System.exit(0);
                }
            }
        } catch (NumberFormatException ex) {
            feedbackLabel.setText("Please enter a valid number.");
        }
        guessField.setText("");
    }

    private void resetGame() {
        Random random = new Random();
        numberToGuess = random.nextInt(100) + 1;
        attempts = 0;
        feedbackLabel.setText(" ");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new NumberGuessingGameGUI().setVisible(true);
        });
    }
}
