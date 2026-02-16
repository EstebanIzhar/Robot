package models;

public class ColorRGB {
    private int rojo;
    private int verde;
    private int azul;
    
    public ColorRGB(int rojo, int verde, int azul) {
        setRojo(rojo);
        setVerde(verde);
        setAzul(azul);
    }
    
    public ColorRGB() {
        this(200, 200, 200); // Gris por defecto
    }
    
    public int getRojo() { return rojo; }
    public int getVerde() { return verde; }
    public int getAzul() { return azul; }
    
    public void setRojo(int rojo) {
        if(rojo >= 0 && rojo <= 255) this.rojo = rojo;
        else this.rojo = 0;
    }
    
    public void setVerde(int verde) {
        if(verde >= 0 && verde <= 255) this.verde = verde;
        else this.verde = 0;
    }
    
    public void setAzul(int azul) {
        if(azul >= 0 && azul <= 255) this.azul = azul;
        else this.azul = 0;
    }
    
    public void setColor(int rojo, int verde, int azul) {
        setRojo(rojo);
        setVerde(verde);
        setAzul(azul);
    }
}