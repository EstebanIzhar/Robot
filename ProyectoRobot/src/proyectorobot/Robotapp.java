
package robotapp;

import processing.core.PApplet;
import models.Robot;
import models.ColorRGB;
import models.Posicion;
import static processing.core.PConstants.CODED;
import static processing.core.PConstants.DOWN;
import static processing.core.PConstants.LEFT;
import static processing.core.PConstants.RIGHT;
import static processing.core.PConstants.UP;

public class Robotapp extends PApplet {
    
    private Robot robot;
    private int velocidadX = 2;
    private int velocidadY = 1;
    
    public static void main(String[] args) {
        PApplet.main(Robotapp.class);
    }
    
    @Override
    public void settings() {
        size(800, 600);
    }
    
    @Override
    public void setup() {
        // Crear robot con posición inicial
        robot = new Robot(300, 200);
    }
    
    @Override
    public void draw() {
        background(200);
        
        // Dibujar el robot
        robot.dibujar(this);
        
        // Mover el robot
        robot.mover(velocidadX, velocidadY);
        
        // Rebote en los bordes
        if(robot.getPosicion().getX() > 700 || robot.getPosicion().getX() < 50) {
            velocidadX *= -1;
        }
        if(robot.getPosicion().getY() > 500 || robot.getPosicion().getY() < 50) {
            velocidadY *= -1;
        }
        
        // Modificar atributos desde draw (ejemplo: cambiar color gradualmente)
        // robot.setColor(frameCount % 255, 100, 150);
    }
    
    @Override
    public void mousePressed() {
        // Cambiar color del robot al hacer clic
        robot.setColor((int)random(255), (int)random(255), (int)random(255));
    }
    
    @Override
    public void keyPressed() {
        if(key == CODED) {
            if(keyCode == UP) robot.moverVertical(-10);
            if(keyCode == DOWN) robot.moverVertical(10);
            if(keyCode == LEFT) robot.moverHorizontal(-10);
            if(keyCode == RIGHT) robot.moverHorizontal(10);
        }
        
        // Cambiar velocidad con teclas
        if(key == '+') velocidadX += 1;
        if(key == '-') velocidadX -= 1;
    }
}