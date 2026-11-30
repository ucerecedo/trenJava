package com.example;
import java.awt.*;
import java.awt.geom.*;

/**
 * Un círculo que puede ser pintado en la pantalla.
 * 
 * @author  Equipo Docente de Fundamentos de Informática, LSI, UNED
 * @version 2008.10.15
 */

public class Circulo extends Figura
{
    private int diametro;
     
    /**
     * Crea un nuevo círculo en la posición indicada.
     * 
     * @param diameter
     * @param color
     */
    public Circulo(int diametro, String color)
    {
        this.diametro = diametro;
        setColor(color);
    }
    
    /**
     * Establece el diámetro del círculo.
     * 
     * @param diametro  el diámetro deseado.
     */
    public void setDiametro(int diametro)
    {
        this.diametro = diametro;   
    }
    
    /**
     * 
     * @return el diámetro actual del círculo.
     */
    public int getDiametro()
    {
        return diametro;
    }

   
    /**
     * Dibuja el círculo en la pantalla.
     * 
     * @param x posición del círculo en el eje X
     * @param y posición del círculo en el eje Y
     */
    public void draw(int x, int y)
    {
        Pizarra pizarra = Pizarra.getPizarra();
        pizarra.draw(this, color, new Ellipse2D.Double(x, y, diametro, diametro));
    }

}
