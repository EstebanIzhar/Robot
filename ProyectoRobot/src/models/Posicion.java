package models;

public class Posicion {
    private int x;
    private int y;
    
    public Posicion(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public Posicion() {
        this(0, 0);
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setPosicion(int x, int y) { this.x = x; this.y = y; }
    
    public void mover(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
}