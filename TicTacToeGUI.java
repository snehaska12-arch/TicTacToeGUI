import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import java.awt.*;
import java.awt.event.*;
import java.util.Random;

import javax.swing.*;

public class TicTacToeGUI extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];

    boolean userTurn = false; // System starts first

    Random random = new Random();

    // CONSTRUCTOR
    public TicTacToeGUI() {

        setTitle("Tic Tac Toe - User vs System");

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

        // SYSTEM FIRST MOVE
        systemMove();
    }

    // USER CLICK
    @Override
    public void actionPerformed(ActionEvent e) {

        // User can play only on user turn
        if (!userTurn) {
            return;
        }

        JButton clickedButton = (JButton) e.getSource();

        // Already filled
        if (!clickedButton.getText().equals("")) {
            return;
        }

        // USER MOVE
        clickedButton.setText("X");

        // CHECK WINNER
        if (checkWinner()) {
            return;
        }

        userTurn = false;

        // SYSTEM MOVE
        systemMove();
    }

    // SYSTEM AUTO MOVE
    public void systemMove() {

        int move;

        do {

            move = random.nextInt(9);

        } while (!buttons[move].getText().equals(""));

        buttons[move].setText("O");

        // CHECK WINNER
        if (checkWinner()) {
            return;
        }

        userTurn = true;
    }

    // CHECK WINNER
    public boolean checkWinner() {

        int[][] wins = {

                {0,1,2},
                {3,4,5},
                {6,7,8},
                {0,3,6},
                {1,4,7},
                {2,5,8},
                {0,4,8},
                {2,4,6}
        };

        for (int[] win : wins) {

            String b1 = buttons[win[0]].getText();
            String b2 = buttons[win[1]].getText();
            String b3 = buttons[win[2]].getText();

            // WINNER FOUND
            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {

                JOptionPane.showMessageDialog(this,
                        b1 + " Wins!");

                // SAVE SCORE
                saveScore(b1);

                // RESET GAME
                resetGame();

                return true;
            }
        }

        // DRAW CHECK
        boolean draw = true;

        for (JButton button : buttons) {

            if (button.getText().equals("")) {

                draw = false;

                break;
            }
        }

        // DRAW
        if (draw) {

            JOptionPane.showMessageDialog(this,
                    "Game Draw!");

            // SAVE DRAW
            saveScore("Draw");

            // RESET GAME
            resetGame();

            return true;
        }

        return false;
    }

    // SAVE SCORE INTO DATABASE
    public void saveScore(String winner) {

        try {

            // LOAD DRIVER
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            // DATABASE CONNECTION
     
            Connection con = DriverManager.getConnection(
    "jdbc:sqlserver://localhost:1433;"
    + "databaseName=tictactoe;"
    + "encrypt=true;"
    + "trustServerCertificate=true;"
    + "integratedSecurity=true"
);
       
       
    
       
        

            // INSERT QUERY
            String query = "INSERT INTO scores(winner) VALUES(?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, winner);

            int rows = pst.executeUpdate();

            System.out.println(rows + " Score Saved!");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // RESET GAME
    public void resetGame() {

        for (JButton button : buttons) {

            button.setText("");
        }

        userTurn = false;

        // SYSTEM STARTS AGAIN
        systemMove();
    }

    // MAIN METHOD
    public static void main(String[] args) {

        new TicTacToeGUI();
    }
}