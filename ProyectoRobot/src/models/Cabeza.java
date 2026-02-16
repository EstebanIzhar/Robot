package models;

import processing.core.PApplet;

public class Cabeza extends Figura {
    private Dimension dimension;
    private boolean tieneAntena;
    
    public Cabeza(Posicion posicion, Dimension dimension, ColorRGB color, boolean tieneAntena) {
        super(posicion, color);
        this.dimension = dimension;
        this.tieneAntena = tieneAntena;
    }
    
    public Cabeza(int x, int y, int ancho, int alto, int r, int g, int b, boolean tieneAntena) {
        super(x, y, r, g, b);
        this.dimension = new Dimension(ancho, alto);
        this.tieneAntena = tieneAntena;
    }
    
    @Override
    public void dibujar(PApplet p) {
        p.fill(color.getRojo(), color.getVerde(), color.getAzul());
        p.rect(posicion.getX(), posicion.getY(), dimension.getAncho(), dimension.getAlto());
        
        // Dibujar ojos
        p.fill(0);
        p.ellipse(posicion.getX() + 10, posicion.getY() + 15, 5, 5);
        p.ellipse(posicion.getX() + 30, posicion.getY() + 15, 5, 5);
        
        // Dibujar antena si tiene
        if(tieneAntena) {
            p.stroke(0);
            p.strokeWeight(2);
            p.line(posicion.getX() + 20, posicion.getY(), posicion.getX() + 20, posicion.getY() - 15);
            p.ellipse(posicion.getX() + 20, posicion.getY() - 18, 5, 5);
        }
    }
    
    public Dimension getDimension() { return dimension; }
    public void setDimension(Dimension dimension) { this.dimension = dimension; }
    public boolean isTieneAntena() { return tieneAntena; }
}