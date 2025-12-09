public class Ball {
    private int x, y, width, height;
    private int speedX, speedY;
    
    public Ball(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speedX = 3;
        this.speedY = -3;
    }
    
    public void move() {
        x += speedX;
        y += speedY;
    }
    
    public void reverseX() {
        speedX = -speedX;
    }
    
    public void reverseY() {
        speedY = -speedY;
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getSpeedX() { return speedX; }
    public int getSpeedY() { return speedY; }
    
    // Setters
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setSpeedX(int speedX) { this.speedX = speedX; }
    public void setSpeedY(int speedY) { this.speedY = speedY; }
}
