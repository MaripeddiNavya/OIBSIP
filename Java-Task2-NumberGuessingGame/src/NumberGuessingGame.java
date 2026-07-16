import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessingGame extends JFrame implements ActionListener {

    JLabel titleLabel, difficultyLabel, guessLabel, resultLabel, attemptsLabel, scoreLabel;

    JComboBox<String> difficultyBox;
    JTextField guessField;

    JButton submitButton, playAgainButton;

    Random random = new Random();

    int randomNumber;
    int maxAttempts;
    int attemptsLeft;
    int roundsPlayed = 0;


    public NumberGuessingGame() {

        setTitle("Number Guessing Game");

        // Open window maximized
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);


        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));


        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;


        titleLabel = new JLabel("NUMBER GUESSING GAME", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));


        difficultyLabel = new JLabel("Difficulty");
        difficultyLabel.setFont(new Font("Arial", Font.BOLD, 22));


        difficultyBox = new JComboBox<>(
                new String[]{"Easy", "Medium", "Hard"}
        );
        difficultyBox.setFont(new Font("Arial", Font.PLAIN, 20));


        guessLabel = new JLabel("Enter Your Guess");
        guessLabel.setFont(new Font("Arial", Font.BOLD, 22));


        guessField = new JTextField();
        guessField.setFont(new Font("Arial", Font.PLAIN, 20));


        submitButton = new JButton("Submit Guess");
        submitButton.setFont(new Font("Arial", Font.BOLD, 20));


        playAgainButton = new JButton("Play Again");
        playAgainButton.setFont(new Font("Arial", Font.BOLD, 20));


        resultLabel = new JLabel("Result:");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 22));


        attemptsLabel = new JLabel();
        attemptsLabel.setFont(new Font("Arial", Font.BOLD, 22));


        scoreLabel = new JLabel("Rounds Played : 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 22));


        int y = 0;


        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);


        y++;
        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = y;
        panel.add(difficultyLabel, gbc);

        gbc.gridx = 1;
        panel.add(difficultyBox, gbc);



        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        panel.add(guessLabel, gbc);


        gbc.gridx = 1;
        panel.add(guessField, gbc);



        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        panel.add(submitButton, gbc);


        gbc.gridx = 1;
        panel.add(playAgainButton, gbc);



        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        panel.add(resultLabel, gbc);



        y++;

        gbc.gridy = y;
        panel.add(attemptsLabel, gbc);



        y++;

        gbc.gridy = y;
        panel.add(scoreLabel, gbc);



        add(panel);



        submitButton.addActionListener(this);
        playAgainButton.addActionListener(this);


        startNewGame();


        setVisible(true);
    }



    private void startNewGame() {

        String level = (String) difficultyBox.getSelectedItem();


        if(level.equals("Easy")) {

            randomNumber = random.nextInt(50) + 1;
            maxAttempts = 10;

        }
        else if(level.equals("Medium")) {

            randomNumber = random.nextInt(100) + 1;
            maxAttempts = 7;

        }
        else {

            randomNumber = random.nextInt(200) + 1;
            maxAttempts = 5;

        }


        attemptsLeft = maxAttempts;


        attemptsLabel.setText(
                "Attempts Left : " + attemptsLeft
        );


        resultLabel.setText("Result:");

        guessField.setText("");

        guessField.requestFocus();
    }



    public void actionPerformed(ActionEvent e) {


        if(e.getSource() == submitButton) {


            try {


                int guess = Integer.parseInt(
                        guessField.getText()
                );


                attemptsLeft--;



                if(guess == randomNumber) {


                    roundsPlayed++;


                    resultLabel.setText(
                            "Correct! You Won!"
                    );


                    scoreLabel.setText(
                            "Rounds Played : " + roundsPlayed
                    );


                    JOptionPane.showMessageDialog(
                            this,
                            "Congratulations! You guessed correctly."
                    );


                    startNewGame();

                    return;

                }


                else if(guess < randomNumber) {


                    resultLabel.setText(
                            "Too Low!"
                    );

                }


                else {


                    resultLabel.setText(
                            "Too High!"
                    );

                }



                attemptsLabel.setText(
                        "Attempts Left : " + attemptsLeft
                );



                if(attemptsLeft == 0) {


                    JOptionPane.showMessageDialog(
                            this,
                            "You Lost! Correct Number was: "
                            + randomNumber
                    );


                    startNewGame();

                }



            }
            catch(Exception ex) {


                JOptionPane.showMessageDialog(
                        this,
                        "Enter a valid number."
                );

            }

        }



        if(e.getSource() == playAgainButton) {


            startNewGame();

        }

    }



    public static void main(String[] args) {

        new NumberGuessingGame();

    }

}