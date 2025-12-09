import java.awt.Color;

public class Brick {
    private int x, y, width, height;
    private Color color;
    private boolean destroyed;
    
    public Brick(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.destroyed = false;
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public Color getColor() { return color; }
    public boolean isDestroyed() { return destroyed; }
    
    // Setters
    public void setDestroyed(boolean destroyed) { this.destroyed = destroyed; }
}
