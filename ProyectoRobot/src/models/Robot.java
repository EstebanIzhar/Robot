package models;

import processing.core.PApplet;
import java.util.ArrayList;

public class Robot extends Figura {
    // COMPOSICIÓN: El robot está compuesto por estas partes
    private Cabeza cabeza;
    private Torso torso;
    private Brazo brazoIzquierdo;
    private Brazo brazoDerecho;
    private Pierna piernaIzquierda;
    private Pierna piernaDerecha;
    
    // AGRAGACIÓN: Lista de accesorios que pueden ser agregados/quitados
    private ArrayList<Figura> accesorios;
    
    // Constructor con todos los parámetros
    public Robot(Posicion posicion, ColorRGB color, 
                 boolean tieneAntena, boolean tieneAccesorios) {
        super(posicion, color);
        
        int x = posicion.getX();
        int y = posicion.getY();
        
        // Inicializar partes del robot (COMPOSICIÓN)
        this.cabeza = new Cabeza(x + 30, y, 40, 40, 
                                 color.getRojo(), color.getVerde(), color.getAzul(), 
                                 tieneAntena);
        
        this.torso = new Torso(x + 20, y + 40, 60, 80, 
                               color.getRojo(), color.getVerde(), color.getAzul());
        
        this.brazoIzquierdo = new Brazo(x, y + 50, 20, 50, 
                                        color.getRojo(), color.getVerde(), color.getAzul(), 
                                        "izquierdo");
        
        this.brazoDerecho = new Brazo(x + 80, y + 50, 20, 50, 
                                      color.getRojo(), color.getVerde(), color.getAzul(), 
                                      "derecho");
        
        this.piernaIzquierda = new Pierna(x + 20, y + 120, 20, 50, 
                                          color.getRojo(), color.getVerde(), color.getAzul(), 
                                          "izquierda");
        
        this.piernaDerecha = new Pierna(x + 60, y + 120, 20, 50, 
                                        color.getRojo(), color.getVerde(), color.getAzul(), 
                                        "derecha");
        
        // Inicializar accesorios (AGREGACIÓN)
        this.accesorios = new ArrayList<>();
        if(tieneAccesorios) {
            agregarAccesoriosPorDefecto();
        }
    }
    
    // Constructor simplificado
    public Robot(int x, int y) {
        this(new Posicion(x, y), new ColorRGB(150, 150, 200), true, true);
    }
    
    private void agregarAccesoriosPorDefecto() {
        // Agregar algunos accesorios (círculos decorativos)
        int x = posicion.getX();
        int y = posicion.getY();
        
        class CirculoDecorativo extends Figura {
            private float radio;
            public CirculoDecorativo(int x, int y, float radio, int r, int g, int b) {
                super(x, y, r, g, b);
                this.radio = radio;
            }
            @Override
            public void dibujar(PApplet p) {
                p.fill(color.getRojo(), color.getVerde(), color.getAzul());
                p.ellipse(posicion.getX(), posicion.getY(), radio * 2, radio * 2);
            }
        }
        
        accesorios.add(new CirculoDecorativo(x + 40, y + 70, 8, 255, 0, 0));
        accesorios.add(new CirculoDecorativo(x + 40, y + 90, 6, 0, 255, 0));
    }
    
    @Override
    public void dibujar(PApplet p) {
        // Dibujar todas las partes del robot
        cabeza.dibujar(p);
        torso.dibujar(p);
        brazoIzquierdo.dibujar(p);
        brazoDerecho.dibujar(p);
        piernaIzquierda.dibujar(p);
        piernaDerecha.dibujar(p);
        
        // Dibujar accesorios (AGREGACIÓN)
        for(Figura accesorio : accesorios) {
            accesorio.dibujar(p);
        }
    }
    
    // Método para cambiar color de todo el robot (modifica desde draw)
    public void setColor(int rojo, int verde, int azul) {
        super.setColor(rojo, verde, azul);
        cabeza.setColor(rojo, verde, azul);
        torso.setColor(rojo, verde, azul);
        brazoIzquierdo.setColor(rojo, verde, azul);
        brazoDerecho.setColor(rojo, verde, azul);
        piernaIzquierda.setColor(rojo, verde, azul);
        piernaDerecha.setColor(rojo, verde, azul);
    }
    
    // Método para mover el robot completo
    @Override
    public void mover(int dx, int dy) {
        super.mover(dx, dy);
        cabeza.mover(dx, dy);
        torso.mover(dx, dy);
        brazoIzquierdo.mover(dx, dy);
        brazoDerecho.mover(dx, dy);
        piernaIzquierda.mover(dx, dy);
        piernaDerecha.mover(dx, dy);
        
        for(Figura accesorio : accesorios) {
            accesorio.mover(dx, dy);
        }
    }
    
    // Métodos específicos para movimiento
    public void moverHorizontal(int velocidad) {
        mover(velocidad, 0);
    }
    
    public void moverVertical(int velocidad) {
        mover(0, velocidad);
    }
    
    // Métodos para agregar/quitar accesorios (AGREGACIÓN)
    public void agregarAccesorio(Figura accesorio) {
        accesorios.add(accesorio);
    }
    
    public void removerAccesorio(int indice) {
        if(indice >= 0 && indice < accesorios.size()) {
            accesorios.remove(indice);
        }
    }
    
    // Getters para las partes (si se necesitan modificar individualmente)
    public Cabeza getCabeza() { return cabeza; }
    public Torso getTorso() { return torso; }
    public Brazo getBrazoIzquierdo() { return brazoIzquierdo; }
    public Brazo getBrazoDerecho() { return brazoDerecho; }
    public Pierna getPiernaIzquierda() { return piernaIzquierda; }
    public Pierna getPiernaDerecha() { return piernaDerecha; }
}