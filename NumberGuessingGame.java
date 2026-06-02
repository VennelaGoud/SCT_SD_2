import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class NumberGuessingGame extends JFrame implements ActionListener {

    private JTextField guessField;
    private JLabel messageLabel;
    private JButton guessButton, newGameButton;

    private int randomNumber;
    private int attempts;

    public NumberGuessingGame() {

        setTitle("Number Guessing Game");
        setSize(400, 250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titleLabel = new JLabel("Guess a Number (1-100)");
        titleLabel.setBounds(110, 20, 200, 30);
        add(titleLabel);

        guessField = new JTextField();
        guessField.setBounds(130, 60, 120, 30);
        add(guessField);

        guessButton = new JButton("Guess");
        guessButton.setBounds(80, 110, 100, 30);
        guessButton.addActionListener(this);
        add(guessButton);

        newGameButton = new JButton("New Game");
        newGameButton.setBounds(200, 110, 100, 30);
        newGameButton.addActionListener(this);
        add(newGameButton);

        messageLabel = new JLabel("Enter your guess!");
        messageLabel.setBounds(80, 160, 250, 30);
        add(messageLabel);

        startNewGame();

        setVisible(true);
    }

    private void startNewGame() {
        Random random = new Random();
        randomNumber = random.nextInt(100) + 1;
        attempts = 0;
        guessField.setText("");
        messageLabel.setText("Enter your guess!");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == guessButton) {
            try {
                int guess = Integer.parseInt(guessField.getText());
                attempts++;

                if (guess < randomNumber) {
                    messageLabel.setText("Too Low! Try Again.");
                }
                else if (guess > randomNumber) {
                    messageLabel.setText("Too High! Try Again.");
                }
                else {
                    messageLabel.setText(
                        "Correct! Attempts: " + attempts
                    );
                    JOptionPane.showMessageDialog(
                        this,
                        "🎉 Congratulations! You guessed the number in "
                                + attempts + " attempts."
                    );
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid number!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }

        if (e.getSource() == newGameButton) {
            startNewGame();
        }
    }

    public static void main(String[] args) {
        new NumberGuessingGame();
    }
}