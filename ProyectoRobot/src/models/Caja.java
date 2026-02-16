package models;
import processing.core.PApplet;

public class Caja extends Figura {
    private Dimension dimension;
    
    public Caja(int x, int y, int ancho, int alto, int color, Borde borde) {
        super(x, y, color, borde);
        this.dimension = new Dimension(ancho, alto);
    }
    
    public Caja(int x, int y, int ancho, int alto, int color) {
        this(x, y, ancho, alto, color, new Borde(2, 0));
    }
    
    public Dimension getDimension() { return dimension; }
    public void setDimension(int ancho, int alto) { dimension.setDimension(ancho, alto); }
    
    @Override
    public void dibujar(PApplet p) {
        p.stroke(borde.getColor());
        p.strokeWeight(borde.getAncho());
        p.fill(color);
        p.rect(posicion.getX(), posicion.getY(), dimension.getAncho(), dimension.getAlto());
    }
}