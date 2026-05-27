import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class MiniShooterGame extends JPanel implements ActionListener, KeyListener {

    Timer timer;

    // Player
    int playerX = 350;
    int playerY = 500;
    int playerSize = 40;

    // Bullet
    ArrayList<Rectangle> bullets = new ArrayList<>();

    // Enemy
    ArrayList<Rectangle> enemies = new ArrayList<>();

    int score = 0;

    public MiniShooterGame() {

        timer = new Timer(20, this);
        timer.start();

        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

        // Add enemies
        for (int i = 0; i < 5; i++) {
            enemies.add(new Rectangle(100 + i * 120, 50, 40, 40));
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, 800, 600);

        // Player
        g.setColor(Color.GREEN);
        g.fillRect(playerX, playerY, playerSize, playerSize);

        // Bullets
        g.setColor(Color.YELLOW);
        for (Rectangle bullet : bullets) {
            g.fillRect(bullet.x, bullet.y, bullet.width, bullet.height);
        }

        // Enemies
        g.setColor(Color.RED);
        for (Rectangle enemy : enemies) {
            g.fillRect(enemy.x, enemy.y, enemy.width, enemy.height);
        }

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 20, 30);

        // Game Over
        if (enemies.isEmpty()) {
            g.setColor(Color.CYAN);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("YOU WIN!", 280, 300);
            timer.stop();
        }
    }

    public void actionPerformed(ActionEvent e) {

        // Move bullets
        for (int i = 0; i < bullets.size(); i++) {
            bullets.get(i).y -= 10;

            if (bullets.get(i).y < 0) {
                bullets.remove(i);
                i--;
            }
        }

        // Enemy movement
        for (Rectangle enemy : enemies) {
            enemy.y += 1;

            if (enemy.y > 550) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "GAME OVER");
                System.exit(0);
            }
        }

        // Collision Detection
        for (int i = 0; i < bullets.size(); i++) {

            Rectangle bullet = bullets.get(i);

            for (int j = 0; j < enemies.size(); j++) {

                Rectangle enemy = enemies.get(j);

                if (bullet.intersects(enemy)) {

                    bullets.remove(i);
                    enemies.remove(j);

                    score += 10;

                    i--;
                    break;
                }
            }
        }

        repaint();
    }

    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        // Left
        if (key == KeyEvent.VK_LEFT && playerX > 0) {
            playerX -= 20;
        }

        // Right
        if (key == KeyEvent.VK_RIGHT && playerX < 740) {
            playerX += 20;
        }

        // Shoot Bullet
        if (key == KeyEvent.VK_SPACE) {
            bullets.add(new Rectangle(playerX + 15, playerY, 10, 20));
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        JFrame frame = new JFrame("PUBG Style Mini Shooter");

        MiniShooterGame game = new MiniShooterGame();

        frame.add(game);

        frame.setSize(800, 600);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
    }
}