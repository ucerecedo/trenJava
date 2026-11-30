package com.example;
import java.awt.*;

/**
 * Un rectángulo que puede ser pintado en la pantalla.
 * 
 * @author  Equipo Docente de Fundamentos de Informática, LSI, UNED
 * @version 2008.10.16
 */
public class Rectangulo extends Figura
{
    private int base;
    private int altura;

     /**
     * Crea un nuevo rectángulo en la posición indicada.
     * 
     * @param base
     * @param altura
     * @param color
     */
    public Rectangulo(int base, int altura, String color)
    {
        this.base = base;
        this.altura = altura;
        setColor(color);
    }

    /**
     * Establece la base del rectángulo
     * 
     * @param base
     */
    public void setBase(int base)
    {
        this.base = base;
    }
    
    /**
     * Establece la altura del rectángulo
     * 
     * @param altura
     */
    public void setAltura(int altura)
    {
        this.altura = altura;
    }
    
    /**
     * 
     * @return la base del rectángulo.
     */
    public int getBase()
    {
        return base;
    }
    
    /**
     * 
     * @return la altura del rectángulo
     */
    public int getAltura()
    {
        return altura;
    }

    
    /**
     * Dibuja el rectángulo en la pantalla.
     * 
     * @param x posición de la figura en el eje X
     * @param y posición de la figura en el eje Y
     */
    public void draw(int x, int y)
    {
        Pizarra pizarra = Pizarra.getPizarra();
        pizarra.draw(this, color,
            new Rectangle(x, y, base, altura));
    }

}
