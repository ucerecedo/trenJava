package com.example;
/**
 * Unha locomotora que pode ser pintada na pantalla.
 * 
 * @author Uxío Cerecedo 
 * @version 20-11-2008
 */
public class Locomotora 
{
    // instance variables 
    private String  marca;
    private String  modelo;
    private int peso;
    private int arrastre_max;
    

   
    
    /**
     * Constructor de obxectos da clase Locomotora
     * 
     * @param marca
     * @param modelo
     * @param peso
     * @param arrastre_max
     * 
     */
    public Locomotora(String marca, String modelo, int peso, int arrastre_max)
    {
        this.marca = marca;
        this.modelo = modelo;
        this.peso = peso;
        this.arrastre_max = arrastre_max;
        
    }

    /**
     * Establece a marca da locomotora
     * 
     * @param  marca Marca da locomotora
     */
    public void setMarca(String marca)
    {
        this.marca = marca;
        
    }
    
    /**
     * Establece o modelo da locomotora
     * 
     * @param  modelo Modelo da locomotora
     */
    public void setModelo(String modelo)
    {
        this.modelo = modelo;
        
    }
    
    /**
     * Establece o peso da locomotora
     * 
     * @param  peso Peso da locomotora
     */
    public void setPeso(int peso)
    {
        this.peso = peso;
        
    }
    
    /**
     * Establece a capacidade de arrastre m�xima da locomotora
     * 
     * @param  arrastre_max Capacidade m�xima de arrastre da locomotora
     */
    public void setArrastre_max(int arrastre_max)
    {
        this.arrastre_max = arrastre_max;
        
    }
    
    /**
     * Devolve a marca da locomotora
     * 
     * @return  Marca da locomotora
     */
    public String getMarca()
    {
       return marca;
        
    }
    
    /**
     * Devolve o modelo da locomotora
     * 
     * @return  Modelo da locomotora
     */
    public String getModelo()
    {
        return modelo;
        
    }
    
    /**
     * Devolve o peso da locomotora
     * 
     * @return  Peso da locomotora
     */
    public int getPeso()
    {
        return peso;
        
    }
    
    /**
     * Devuelve a capacidade de arrastre m�xima da locomotora
     * 
     * @return  Capacidade de arrastre m�xima da locomotora
     */
    public int getArrastre_max()
    {
        return arrastre_max;
        
    }
    
    /**
     * Debuxa a locomotora na pizarra.
     * 
     * @param x posición da locomotora no eixe X
     * @param y posición da locomotora no eixe Y
     */
    public void draw(int x, int y)
    {
        Circulo roda1 = new Circulo (30, "gris");
        roda1.draw(x+10, y+80);
        Circulo roda2 = new Circulo (30, "gris");
        roda2.draw(x+40, y+80);
        Circulo roda3 = new Circulo (30, "gris");
        roda3.draw(x+130, y+80);
        
        Rectangulo parte_Atras = new Rectangulo(60, 90, "negro");
        parte_Atras.draw(x,y);
        
        Rectangulo venta = new Rectangulo (40, 30, "azul");
        venta.draw(x+10, y+10);
        
        Rectangulo corpo = new Rectangulo (120, 40, "negro");
        corpo.draw(x+60, y+50);
        
        Rectangulo cheminea = new Rectangulo (30, 40, "negro");
        cheminea.draw(x+130, y+10); 
        
        Triangulo cheminea_Arriba = new Triangulo (-20, 60, "negro");
        cheminea_Arriba.draw(x+143,y+30);
            
        Triangulo diante = new Triangulo (20, 40, "negro");
        diante.draw(x+180, y+70);
         
    }
    
    

}
