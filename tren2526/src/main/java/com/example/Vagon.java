package com.example;
/**
 * Vag�n que pode ser debuxado na pizarra dependendo da s�a carga.
 * 
 * @author Ux�o Cerecedo
 * @version 20-11-2008
 */
public class Vagon
{
    int pesoSenCarga;
    int pesoMaximo;
    String tipoCarga;
    int pesoCarga;

    /**
     * Constructor para obxectos de tipo Vagon
     * @param pesoSenCarga
     * @param pesoMaximo
     * @param tipoCarga
     * @param pesoCarga
     */
    public Vagon(int pesoSenCarga, int pesoMaximo, String tipoCarga, int pesoCarga)
    {
        this.pesoSenCarga = pesoSenCarga;
        this.pesoMaximo = pesoMaximo;
        this.tipoCarga = tipoCarga;
        this.pesoCarga = pesoCarga;
    }

    /**
     * Establece o peso sen carga do vag�n
     * 
     * @param pesoSenCarga
     */
    public void setPesoSenCarga(int pesoSenCarga)
    {
        this.pesoSenCarga = pesoSenCarga;
    }

     /**
     * EStablece o peso m�ximo do vag�n
     * 
     * @param pesoMaximo
     */
    public void setPesoMaximo(int pesoMaximo)
    {
        this.pesoMaximo = pesoMaximo;
    }
    
     /**
     * Establece o tipo de carga do vag�n
     * 
     * @param tipoCarga
     */
    public void setTipoCarga(String tipoCarga)
    {
        this.tipoCarga = tipoCarga;
    }
    
     /**
     * Establece o peso da carga do vag�n
     * 
     * @param pesoCarga
     */
    public void setPesoCarga(int pesoCarga)
    {
        this.pesoCarga = pesoCarga;
    }
    
     /**
     * Devolve o peso sein carga do vag�n
     * 
     * @return pesoSenCarga
     */
    public int getPesoSenCarga()
    {
        return pesoSenCarga;
    }

     /**
     * Devolve o peso m�ximo do vag�n
     * 
     * @return pesoMaximo
     */
    public int getPesoMaximo()
    {
        return pesoMaximo;
    }
    
     /**
     * Devolve o tipo de carga do vag�n
     * 
     * @return tipoCarga
     */
    public String getTipoCarga()
    {
        return tipoCarga;
    }
    
     /**
     * Devolve o peso da carga do vag�n
     * 
     * @return pesoCarga
     */
    public int getPesoCarga()
    {
        return pesoCarga;
    }
    
    
     /**
     * Debuxa o vag�n na pizarra dependendo da carga.
     * 
     * @param x posición do vag�n no eixe X
     * @param y posición do vag�n no eixe Y
     */
    public void draw(int x, int y)
    {
        Circulo roda1 = new Circulo (30, "gris");
        roda1.draw(x+10, y+60);
        Circulo roda2 = new Circulo (30, "gris");
        roda2.draw(x+80, y+60);
        
        Rectangulo corpo = new Rectangulo (120, 60, "rojo");
        corpo.draw(x, y+10);
        
        /*Os 3 tri�ngulos do centro deb�xanse sempre, e se a carga
         * do vag�n � igual � carga m�xima que puede transportar
         * (carga completa)  deb�xanse os outros tres
         */
        Triangulo tri3 = new Triangulo (10, 20, "negro");
        tri3.draw(x+50,y);
        Triangulo tri4 = new Triangulo (10, 20, "negro");
        tri4.draw(x+70,y);
        Triangulo tri5 = new Triangulo (10, 20, "negro");
        tri5.draw(x+90,y);
        if(this.getPesoCarga()== this.getPesoMaximo())
        {
            Triangulo tri1 = new Triangulo (10, 20, "negro");
            tri1.draw(x+10,y);
            Triangulo tri2 = new Triangulo (10, 20, "negro");
            tri2.draw(x+30,y);
            Triangulo tri6 = new Triangulo (10, 20, "negro");
            tri6.draw(x+110,y);
        }
        
        
        
    }
    
    /**
     * Instancia os dous vag�ns pedidos na pr�ctica
     */
    public void main ()
    {
        
    }
    
}