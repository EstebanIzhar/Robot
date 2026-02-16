package models;
import processing.core.PApplet;
import java.util.ArrayList;

public class Sol extends Figura {
    private Circulo solCentral;
    private ArrayList<Caja> rayos;
    private int direccion = 3;
    
    public Sol(int x, int y) {
        super(x, y, 0xFFFF00, new Borde(2, 0));
        solCentral = new Circulo(x, y, 40, 0xFFFF00);
        rayos = new ArrayList<>();
        
        rayos.add(new Caja(x+45, y-5, 15, 10, 0xFFC800));
        rayos.add(new Caja(x-30, y-5, 15, 10, 0xFFC800));
        rayos.add(new Caja(x-5, y+45, 10, 15, 0xFFC800));
        rayos.add(new Caja(x-5, y-30, 10, 15, 0xFFC800));
        rayos.add(new Caja(x+35, y-25, 12, 8, 0xFFC800));
        rayos.add(new Caja(x+35, y+20, 12, 8, 0xFFC800));
        rayos.add(new Caja(x-25, y-25, 8, 12, 0xFFC800));
        rayos.add(new Caja(x-25, y+20, 8, 12, 0xFFC800));
    }
    
    @Override
    public void dibujar(PApplet p) {
        for(Caja rayo : rayos) rayo.dibujar(p);
        solCentral.dibujar(p);
    }
    
    public void moverHorizontal() {
        solCentral.mover(direccion, 0);
        for(Caja rayo : rayos) rayo.mover(direccion, 0);
        posicion.mover(direccion, 0);
        if(posicion.getX() > 550 || posicion.getX() < 50) direccion *= -1;
    }
}