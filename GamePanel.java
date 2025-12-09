import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private static final int PANEL_WIDTH = 800;
    private static final int PANEL_HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 30;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    
    private Timer timer;
    private boolean gameRunning;
    private boolean gameWon;
    private boolean gameOver;
    
    // Game objects
    private Paddle paddle;
    private Ball ball;
    private List<Brick> bricks;
    private int score;
    private int lives;
    
    public GamePanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        
        initializeGame();
        
        timer = new Timer(16, this); // ~60 FPS
        timer.start();
    }
    
    private void initializeGame() {
        gameRunning = true;
        gameWon = false;
        gameOver = false;
        score = 0;
        lives = 3;
        
        // Initialize paddle
        paddle = new Paddle(PANEL_WIDTH / 2 - PADDLE_WIDTH / 2, PANEL_HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        
        // Initialize ball
        ball = new Ball(PANEL_WIDTH / 2, PANEL_HEIGHT / 2, BALL_SIZE, BALL_SIZE);
        
        // Initialize bricks
        bricks = new ArrayList<>();
        createBricks();
    }
    
    private void createBricks() {
        int startX = (PANEL_WIDTH - (BRICK_COLS * BRICK_WIDTH + (BRICK_COLS - 1) * 5)) / 2;
        int startY = 50;
        
        Color[] colors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.BLUE};
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = startX + col * (BRICK_WIDTH + 5);
                int y = startY + row * (BRICK_HEIGHT + 5);
                bricks.add(new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT, colors[row]));
            }
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning && !gameOver && !gameWon) {
            updateGame();
        }
        repaint();
    }
    
    private void updateGame() {
        ball.move();
        
        // Check ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= PANEL_WIDTH - BALL_SIZE) {
            ball.reverseX();
        }
        if (ball.getY() <= 0) {
            ball.reverseY();
        }
        
        // Check ball collision with paddle
        if (ball.getY() + BALL_SIZE >= paddle.getY() && 
            ball.getY() <= paddle.getY() + PADDLE_HEIGHT &&
            ball.getX() + BALL_SIZE >= paddle.getX() && 
            ball.getX() <= paddle.getX() + PADDLE_WIDTH) {
            ball.reverseY();
            // Add some spin based on where ball hits paddle
            double hitPos = (ball.getX() - paddle.getX()) / (double)PADDLE_WIDTH;
            ball.setSpeedX((int)((hitPos - 0.5) * 10));
        }
        
        // Check ball collision with bricks
        for (int i = bricks.size() - 1; i >= 0; i--) {
            Brick brick = bricks.get(i);
            if (ball.getX() + BALL_SIZE >= brick.getX() && 
                ball.getX() <= brick.getX() + BRICK_WIDTH &&
                ball.getY() + BALL_SIZE >= brick.getY() && 
                ball.getY() <= brick.getY() + BRICK_HEIGHT) {
                
                bricks.remove(i);
                ball.reverseY();
                score += 10;
                
                if (bricks.isEmpty()) {
                    gameWon = true;
                    gameRunning = false;
                }
            }
        }
        
        // Check if ball fell below paddle
        if (ball.getY() > PANEL_HEIGHT) {
            lives--;
            if (lives <= 0) {
                gameOver = true;
                gameRunning = false;
            } else {
                // Reset ball position
                ball.setX(PANEL_WIDTH / 2);
                ball.setY(PANEL_HEIGHT / 2);
                ball.setSpeedX(3);
                ball.setSpeedY(-3);
            }
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw paddle
        g2d.setColor(Color.WHITE);
        g2d.fillRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
        
        // Draw ball
        g2d.setColor(Color.WHITE);
        g2d.fillOval(ball.getX(), ball.getY(), ball.getWidth(), ball.getHeight());
        
        // Draw bricks
        for (Brick brick : bricks) {
            g2d.setColor(brick.getColor());
            g2d.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            g2d.setColor(Color.WHITE);
            g2d.drawRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
        }
        
        // Draw UI
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 10, 30);
        g2d.drawString("Lives: " + lives, 10, 60);
        
        // Draw game over messages
        if (gameOver) {
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("GAME OVER", PANEL_WIDTH / 2 - 150, PANEL_HEIGHT / 2);
            g2d.setFont(new Font("Arial", Font.BOLD, 24));
            g2d.drawString("Press R to Restart", PANEL_WIDTH / 2 - 100, PANEL_HEIGHT / 2 + 50);
        }
        
        if (gameWon) {
            g2d.setColor(Color.GREEN);
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("YOU WIN!", PANEL_WIDTH / 2 - 120, PANEL_HEIGHT / 2);
            g2d.setFont(new Font("Arial", Font.BOLD, 24));
            g2d.drawString("Press R to Restart", PANEL_WIDTH / 2 - 100, PANEL_HEIGHT / 2 + 50);
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        
        if (key == KeyEvent.VK_LEFT && paddle.getX() > 0) {
            paddle.moveLeft();
        }
        if (key == KeyEvent.VK_RIGHT && paddle.getX() < PANEL_WIDTH - PADDLE_WIDTH) {
            paddle.moveRight();
        }
        if (key == KeyEvent.VK_R && (gameOver || gameWon)) {
            initializeGame();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void keyTyped(KeyEvent e) {}
}
