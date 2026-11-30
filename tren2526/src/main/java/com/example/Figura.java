package com.example;
/**
 * Una figura geométrica que se ubicará en unas coordenadas x e y,
 * tendrá un color determinado y será capaz de pintarse en pantalla.
 * 
 * @author  Equipo Docente de Fundamentos de Informática, LSI, UNED
 * @version 2008.10.17
 */

public abstract class Figura
{
    protected String color;


    /**
     * Cambia el color de la figura. Colores válidos: "rojo",
     * "amarillo", "azul", "verde", "morado", "gris" y "negro".
     * Si se escoge un color no válido, se utilizará el negro
     * por defecto.
     * 
     * @param newColor  el nuevo color de la figura.
     */
    public void setColor(String newColor)
    {
        color = newColor;
    }
    
    /**
     * Devuelve el color de la figura
     */
    public String getColor()
    {
        return color;
    }
    
    /**
     * Borra la figura de la pizarra.
     */
    public void erase()
    {
        Pizarra pizarra = Pizarra.getPizarra();
        pizarra.erase(this);
    }
    
    /**
     * Dibuja la figura en la pantalla.
     * Este método es diferente dependiendo de la figura que
     * se desee pintar en la pizarra, por lo que cada una de
     * las clases hijas implementará el suyo. Al definirlo
     * como abstract no necesitamos implementarlo aquí, pero
     * obligamos a las clases que hereden de ésta a
     * a implementarlo (en otras palabras, obligamos a que
     * toda Figura tenga este método)
     * 
     * @param x posición de la figura en el eje X
     * @param y posición de la figura en el eje Y
     */
    public abstract void draw(int x, int y);
    
    
   
    
}
