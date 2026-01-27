import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MovingCircle extends JPanel implements KeyListener, ActionListener {

    private int circleX = 100;
    private int circleY = 100;
    private int circleRadius = 20;
    private int circleSpeed = 5;

    private boolean upPressed, downPressed, leftPressed, rightPressed;
    private Timer timer;

    public MovingCircle() {
        setFocusable(true);
        addKeyListener(this);

        timer = new Timer(10, this); // Calls actionPerformed every 10 milliseconds
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillOval(circleX, circleY, circleRadius * 2, circleRadius * 2);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_UP) {
            upPressed = true;
        }
        if (key == KeyEvent.VK_DOWN) {
            downPressed = true;
        }
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_UP) {
            upPressed = false;
        }
        if (key == KeyEvent.VK_DOWN) {
            downPressed = false;
        }
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move depending on which keys are currently pressed
        if (upPressed) {
            circleY -= circleSpeed;
        }
        if (downPressed) {
            circleY += circleSpeed;
        }
        if (leftPressed) {
            circleX -= circleSpeed;
        }
        if (rightPressed) {
            circleX += circleSpeed;
        }

        // Keep within window bounds
        if (circleX < 0) circleX = 0;
        if (circleY < 0) circleY = 0;
        if (circleX > getWidth() - circleRadius * 2) circleX = getWidth() - circleRadius * 2;
        if (circleY > getHeight() - circleRadius * 2) circleY = getHeight() - circleRadius * 2;

        repaint(); // Refresh screen
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Moving Circle - Smooth Movement");
        MovingCircle movingCircle = new MovingCircle();
        frame.add(movingCircle);
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
