package models;

public class Borde {
    private int ancho, color;
    public Borde(int ancho, int color) { this.ancho = ancho; this.color = color; }
    public Borde() { this(2, 0); }
    public int getAncho() { return ancho; }
    public int getColor() { return color; }
    public void setAncho(int ancho) { if(ancho < 10) this.ancho = ancho; }
    public void setColor(int color) { this.color = color; }
}