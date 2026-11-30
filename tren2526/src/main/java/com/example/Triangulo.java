package com.example;
import java.awt.*;

/**
 * Un cuadrado que puede ser pintado en la pantalla.
 * 
 * @author  Equipo Docente de Fundamentos de Informática, LSI, UNED
 * @version 2008.10.15
 */

public class Triangulo extends Figura
{
    private int alto;
    private int ancho;
    
    /**
     * Crea un nuevo triángulo en la posición indicada.
     * 
     * @param alto
     * @param ancho
     * @param color
     */
    public Triangulo(int alto, int ancho, String color)
    {
        this.alto = alto;
        this.ancho = ancho;
        setColor(color);
    }

    /**
     * Establece el alto del triángulo
     * 
     * @param alto
     */
    public void setAlto(int alto)
    {
        this.alto = alto;
    }
        
    /**
     * Establece el ancho del triángulo
     * 
     * @param ancho
     */
    public void setAncho(int ancho)
    {
        this.ancho = ancho;
    }
    
    /**
     * 
     * @return el alto del triángulo
     */
    public int getAlto()
    {
        return alto;
    }
    
    
    /**
     * 
     * @return el ancho del triángulo
     */
    public int getAncho()
    {
        return ancho;
    }

    /**
     * Dibuja el triángulo en la pantalla.
     * 
     * @param x posición del triángulo en el eje X
     * @param y posición del triángulo en el eje Y
     */
    public void draw(int x, int y)
    {
        Pizarra pizarra = Pizarra.getPizarra();
        int[] xpoints = { x, x + (ancho/2), x - (ancho/2) };
        int[] ypoints = { y, y + alto, y + alto };
        pizarra.draw(this, color, new Polygon(xpoints, ypoints, 3));
    }

    
}
