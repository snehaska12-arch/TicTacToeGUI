import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Random;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {

    Timer timer;
    int birdY = 300;
    int velocity = 0;
    int gravity = 1;

    int pipeX = 800;
    int gapY;

    int score = 0;

    Random rand = new Random();

    public FlappyBird() {

        timer = new Timer(20, this);
        timer.start();

        addKeyListener(this);
        setFocusable(true);

        generatePipe();
    }

    public void generatePipe() {
        gapY = rand.nextInt(300) + 100;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Sky Background
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, 800, 600);

        // Bird
        g.setColor(Color.YELLOW);
        g.fillOval(100, birdY, 30, 30);

        // Pipes
        g.setColor(Color.GREEN);

        // Top Pipe
        g.fillRect(pipeX, 0, 80, gapY);

        // Bottom Pipe
        g.fillRect(pipeX, gapY + 150, 80, 600);

        // Score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 20, 40);

        // Collision
        Rectangle bird = new Rectangle(100, birdY, 30, 30);

        Rectangle topPipe = new Rectangle(pipeX, 0, 80, gapY);
        Rectangle bottomPipe = new Rectangle(pipeX, gapY + 150, 80, 600);

        if (bird.intersects(topPipe) || bird.intersects(bottomPipe)
                || birdY > 570 || birdY < 0) {

            timer.stop();

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", 220, 300);
        }
    }

    public void actionPerformed(ActionEvent e) {

        velocity += gravity;
        birdY += velocity;

        pipeX -= 5;

        // Reset Pipes
        if (pipeX < -80) {
            pipeX = 800;
            generatePipe();
            score++;
        }

        repaint();
    }

    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            velocity = -10;
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        JFrame frame = new JFrame("Flappy Bird Clone");

        FlappyBird game = new FlappyBird();

        frame.add(game);

        frame.setSize(800, 600);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
    }
}