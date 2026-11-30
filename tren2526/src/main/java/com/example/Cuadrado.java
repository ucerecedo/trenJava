package com.example;
import java.awt.*;

/**
 * Un cuadrado que puede ser pintado en la pantalla.
 * 
 * @author  Equipo Docente de Fundamentos de Informática, LSI, UNED
 * @version 2008.10.15
 */

public class Cuadrado extends Figura
{
    private int lado;

     /**
     * Crea un nuevo cuadrado en la posición indicada.
     * 
     * @param lado
     * @param color
     */
    public Cuadrado(int lado, String color)
    {
        this.lado = lado;
        setColor(color);
    }
    
    /**
     * Establece el lado del cuadrado
     * 
     * @param lado
     */
    public void setLado(int lado)
    {
        this.lado = lado;
    }
    
    /**
     * 
     * @return el lado del cuadrado
     */
    public int getLado()
    {
        return lado;
    }

    /**
     * Dibuja el cuadrado en la pantalla.
     * 
     * @param x posición del cuadrado en el eje X
     * @param y posición del cuadrado en el eje Y
     */
    public void draw(int x, int y)
    {
        Pizarra pizarra = Pizarra.getPizarra();
        pizarra.draw(this, color,
            new Rectangle(x, y, lado, lado));
    }

}
