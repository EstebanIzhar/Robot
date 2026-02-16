package models;

import processing.core.PApplet;

public abstract class Figura {
    protected Posicion posicion;
    protected ColorRGB color;
    
    public Figura(Posicion posicion, ColorRGB color) {
        this.posicion = posicion;
        this.color = color;
    }
    
    public Figura(int x, int y, int r, int g, int b) {
        this(new Posicion(x, y), new ColorRGB(r, g, b));
    }
    
    public abstract void dibujar(PApplet p);
    
    // Métodos para modificar atributos desde draw
    public void setColor(int rojo, int verde, int azul) {
        this.color.setColor(rojo, verde, azul);
    }
    
    public void mover(int dx, int dy) {
        this.posicion.mover(dx, dy);
    }
    
    // Getters y Setters
    public Posicion getPosicion() { return posicion; }
    public void setPosicion(Posicion posicion) { this.posicion = posicion; }
    public void setPosicion(int x, int y) { posicion.setPosicion(x, y); }
    
    public ColorRGB getColor() { return color; }
    public void setColor(ColorRGB color) { this.color = color; }
}