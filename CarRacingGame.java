import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CarRacingGame extends JPanel implements ActionListener, KeyListener {

    Timer timer;

    int carX = 250;
    int carY = 500;

    int obstacleX = 250;
    int obstacleY = 0;

    int score = 0;

    public CarRacingGame() {
        timer = new Timer(20, this);
        timer.start();

        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Road Background
        g.setColor(Color.GRAY);
        g.fillRect(100, 0, 400, 700);

        // Road Lines
        g.setColor(Color.WHITE);
        for (int i = 0; i < 700; i += 100) {
            g.fillRect(290, i, 20, 50);
        }

        // Player Car
        g.setColor(Color.BLUE);
        g.fillRect(carX, carY, 50, 100);

        // Obstacle Car
        g.setColor(Color.RED);
        g.fillRect(obstacleX, obstacleY, 50, 100);

        // Score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 20, 30);

        // Collision Detection
        Rectangle player = new Rectangle(carX, carY, 50, 100);
        Rectangle obstacle = new Rectangle(obstacleX, obstacleY, 50, 100);

        if (player.intersects(obstacle)) {
            timer.stop();

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 180, 350);
        }
    }

    public void actionPerformed(ActionEvent e) {

        obstacleY += 10;

        // Reset obstacle
        if (obstacleY > 700) {
            obstacleY = 0;
            obstacleX = 100 + (int)(Math.random() * 350);
            score++;
        }

        repaint();
    }

    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        // Left Movement
        if (key == KeyEvent.VK_LEFT && carX > 100) {
            carX -= 20;
        }

        // Right Movement
        if (key == KeyEvent.VK_RIGHT && carX < 450) {
            carX += 20;
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        JFrame frame = new JFrame("Car Racing Game");

        CarRacingGame game = new CarRacingGame();

        frame.add(game);
        frame.setSize(600, 700);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
    }
}