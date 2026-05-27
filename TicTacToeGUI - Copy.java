import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeGUI extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];
    boolean playerX = true;

    public TicTacToeGUI() {

        setTitle("Tic Tac Toe");
        setSize(400, 400);
        setLayout(new GridLayout(3, 3));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
            buttons[i].addActionListener(this);
            add(buttons[i]);
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        JButton buttonClicked = (JButton) e.getSource();

        if (!buttonClicked.getText().equals("")) {
            return;
        }

        if (playerX) {
            buttonClicked.setText("X");
        } else {
            buttonClicked.setText("O");
        }

        playerX = !playerX;

        checkWinner();
    }

    public void checkWinner() {

        String[][] wins = {
                {"0", "1", "2"},
                {"3", "4", "5"},
                {"6", "7", "8"},
                {"0", "3", "6"},
                {"1", "4", "7"},
                {"2", "5", "8"},
                {"0", "4", "8"},
                {"2", "4", "6"}
        };

        for (String[] win : wins) {

            String b1 = buttons[Integer.parseInt(win[0])].getText();
            String b2 = buttons[Integer.parseInt(win[1])].getText();
            String b3 = buttons[Integer.parseInt(win[2])].getText();

            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {

                JOptionPane.showMessageDialog(this,
                        "Player " + b1 + " Wins!");

                resetGame();
                return;
            }
        }

        boolean draw = true;

        for (JButton button : buttons) {
            if (button.getText().equals("")) {
                draw = false;
            }
        }

        if (draw) {
            JOptionPane.showMessageDialog(this, "Game Draw!");
            resetGame();
        }
    }

    public void resetGame() {

        for (JButton button : buttons) {
            button.setText("");
        }

        playerX = true;
    }

    public static void main(String[] args) {
        new TicTacToeGUI();
    }
}