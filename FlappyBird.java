import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class FlappyBird implements ActionListener, KeyListener {

    private final int WIDTH = 1600, HEIGHT = 880;
    private int yMotion, score;
    private boolean gameOver, started;
    private final ArrayList<Rectangle> pipes;
    private final JFrame jframe;
    private final JPanel panel;
    private Rectangle bird;
    private final Timer timer;
    private final Random random;

    public FlappyBird() {
        jframe = new JFrame();
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                draw(g);
            }
        };

        pipes = new ArrayList<>();
        bird = new Rectangle(WIDTH / 2 - 10, HEIGHT / 2 - 10, 20, 20);
        random = new Random();
        timer = new Timer(20, this);

        jframe.setTitle("Flappy Bird");
        jframe.setSize(WIDTH, HEIGHT);
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // jframe.setResizable(false);
        jframe.add(panel);
        jframe.addKeyListener(this);
        jframe.setVisible(true);

        addPipe(true);
        addPipe(true);
        addPipe(true);
        addPipe(true);

        timer.start();
    }

    private void addPipe(boolean start) {
        int space = 270;
        int width = 80;
        int height = 50 + random.nextInt(400);

        if (start) {
            pipes.add(new Rectangle(WIDTH + width + pipes.size() * 300, HEIGHT - height - 120, width, height));
            pipes.add(new Rectangle(WIDTH + width + (pipes.size() - 1) * 300, 0, width, HEIGHT - height - space));
        } else {
            pipes.add(new Rectangle(pipes.get(pipes.size() - 1).x + 600, HEIGHT - height - 120, width, height));
            pipes.add(new Rectangle(pipes.get(pipes.size() - 1).x, 0, width, HEIGHT - height - space));
        }
    }

    private void paintPipe(Graphics g, Rectangle pipe) {
        g.setColor(Color.green.darker());
        g.fillRect(pipe.x, pipe.y, pipe.width, pipe.height);
    }

    private void draw(Graphics g) {
        // Background
        g.setColor(Color.cyan);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Ground
        g.setColor(Color.orange);
        g.fillRect(0, HEIGHT - 100, WIDTH, 1120);

        // Bird
        g.setColor(Color.red);  
        g.fillRect(bird.x, bird.y, bird.width, bird.height);

        // Pipes
        for (Rectangle pipe : pipes) {
            paintPipe(g, pipe);
        }

        // Score and messages
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.BOLD, 50));

        if (!started) {
            g.drawString("Press SPACE to Start", 150, HEIGHT / 2 - 50);
        }

        if (gameOver) {
            g.drawString("Game Over", 250, HEIGHT / 2 - 50);
        }

        if (!gameOver && started) {
            g.drawString(String.valueOf(score), WIDTH / 2 - 25, 100);
        }
    }

    private void jump() {
        if (gameOver) {
            bird = new Rectangle(WIDTH / 2 - 10, HEIGHT / 2 - 10, 20, 20);
            pipes.clear();
            yMotion = 0;
            score = 0;

            addPipe(true);
            addPipe(true);
            addPipe(true);
            addPipe(true);

            gameOver = false;
        }

        if (!started) {
            started = true;
        }

        if (yMotion > 0) {
            yMotion = 0;
        }

        yMotion -= 10;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int speed = 10;

        if (started) {
            for (int i = 0; i < pipes.size(); i++) {
                Rectangle pipe = pipes.get(i);
                pipe.x -= speed;
            }

            if (pipes.get(0).x + pipes.get(0).width < 0) {
                pipes.remove(0);
                pipes.remove(0);

                addPipe(false);
            }

            bird.y += yMotion;

            if (yMotion < 15) {
                yMotion += 2;
            }

            for (Rectangle pipe : pipes) {
                if (pipe.intersects(bird)) {
                    gameOver = true;
                    bird.x = pipe.x - bird.width;
                }
            }

            if (bird.y > HEIGHT - 120 || bird.y < 0) {
                gameOver = true;
            }

            if (bird.y + yMotion >= HEIGHT - 120) {
                bird.y = HEIGHT - 120 - bird.height;
            }

            if (!gameOver && started) {
                score++;
            }
        }

        panel.repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            jump();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {}

    public static void main(String[] args) {
        new FlappyBird();
    }
}
