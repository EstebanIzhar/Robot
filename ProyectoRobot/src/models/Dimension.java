package models;

public class Dimension {
    private int ancho;
    private int alto;
    
    public Dimension(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
    }
    
    public Dimension() {
        this(0, 0);
    }
    
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
    
    public void setAncho(int ancho) { this.ancho = ancho; }
    public void setAlto(int alto) { this.alto = alto; }
    public void setDimension(int ancho, int alto) { this.ancho = ancho; this.alto = alto; }
}