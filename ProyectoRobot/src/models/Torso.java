package models;

import processing.core.PApplet;

public class Torso extends Figura {
    private Dimension dimension;
    
    public Torso(Posicion posicion, Dimension dimension, ColorRGB color) {
        super(posicion, color);
        this.dimension = dimension;
    }
    
    public Torso(int x, int y, int ancho, int alto, int r, int g, int b) {
        super(x, y, r, g, b);
        this.dimension = new Dimension(ancho, alto);
    }
    
    @Override
    public void dibujar(PApplet p) {
        p.fill(color.getRojo(), color.getVerde(), color.getAzul());
        p.rect(posicion.getX(), posicion.getY(), dimension.getAncho(), dimension.getAlto());
    }
    
    public Dimension getDimension() { return dimension; }
    public void setDimension(Dimension dimension) { this.dimension = dimension; }
}