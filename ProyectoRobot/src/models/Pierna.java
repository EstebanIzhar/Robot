package models;

import processing.core.PApplet;

public class Pierna extends Figura {
    private Dimension dimension;
    private String lado; // "izquierda" o "derecha"
    
    public Pierna(Posicion posicion, Dimension dimension, ColorRGB color, String lado) {
        super(posicion, color);
        this.dimension = dimension;
        this.lado = lado;
    }
    
    public Pierna(int x, int y, int ancho, int alto, int r, int g, int b, String lado) {
        super(x, y, r, g, b);
        this.dimension = new Dimension(ancho, alto);
        this.lado = lado;
    }
    
    @Override
    public void dibujar(PApplet p) {
        p.fill(color.getRojo(), color.getVerde(), color.getAzul());
        p.rect(posicion.getX(), posicion.getY(), dimension.getAncho(), dimension.getAlto());
    }
    
    public Dimension getDimension() { return dimension; }
    public void setDimension(Dimension dimension) { this.dimension = dimension; }
    public String getLado() { return lado; }
}