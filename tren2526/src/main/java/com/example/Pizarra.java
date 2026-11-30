package com.example;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.*;

/**
 * La clase Pizarra permite dibujar en una ventana diversas figuras
 * geométricas. 
 *
 * @author: Bruce Quig
 * @author: Michael Kolling (mik)
 * @modified Equipo Docente de Fundamentos de Informática, LSI, UNED
 * @version 2008.10.17

 */
public class Pizarra
{
    // Nota: La implementación de esta clase (concretamente el manejo de
    // las figuras y los colores) es is slightly more complex than necessary. This
    // is done on purpose to keep the interface and instance fields of the
    // shape objects in this project clean and simple for educational purposes.

    private static Pizarra pizarraSingleton;
    
    private static int MARGEN_SCROLL = 20;

    /**
     * Factoría para la creación del objeto pizarra. Utilizaremos un
     * "singleton", lo que nos permite tener un sólo objeto Pizarra
     * usado por diversas clases de forma estática.
     */
    public static Pizarra getPizarra()
    {
        if(pizarraSingleton == null) {
            pizarraSingleton = new Pizarra("BlueJ Shapes Demo", 600, 600, 
                                         Color.white);
        }
        pizarraSingleton.setVisible(true);
        return pizarraSingleton;
    }

    //  ----- instancia -----

    private JFrame frame;
    private PizarraPane pizarra;
    private Graphics2D graphic;
    private Color backgroundColor;
    private Image pizarraImage;
    private List<Object> objects;
    private HashMap<Object, ShapeDescription> shapes;
    
    private int anchoActual, altoActual;
    
    /**
     * Create a Pizarra.
     * @param title    título de la ventana
     * @param width    ancho de la pizarra
     * @param height   alto de la pizarra
     * @param bgColor color de fondo de la pizarra
     */
    private Pizarra(String title, int width, int height, Color bgColor)
    {
        frame = new JFrame();
        pizarra = new PizarraPane();
        
        JScrollPane scroller = new JScrollPane(pizarra);
        
        frame.setContentPane(scroller);
        frame.setTitle(title);
        pizarra.setPreferredSize(new Dimension(width, height));
        backgroundColor = bgColor;
        frame.pack();
        objects = new ArrayList<Object>();
        shapes = new HashMap<Object, ShapeDescription>();
    }

    /**
     * Hace visible o no la pizarra y en el primer caso la coloca delante
     * del resto de ventanas en pantalla. También puede utilizarse este
     * método para traer al frente la ventana de una pizarra que ya era
     * visible.
     * 
     * @param visible  boolean visibilidad de la pizarra (true o false) 
     */
    public void setVisible(boolean visible)
    {
        if(graphic == null) {
            // La primera vez se instancia una imagen que se utilizará
            // para pintar el contenido de la pizarra, y luego se
            // volcará en la ventana de la misma.
            Dimension size = pizarra.getSize();
            pizarraImage = pizarra.createImage(size.width, size.height);
            graphic = (Graphics2D)pizarraImage.getGraphics();
            graphic.setColor(backgroundColor);
            graphic.fillRect(0, 0, size.width, size.height);
            graphic.setColor(Color.black);
        }
        frame.setVisible(visible);
    }

    /**
     * Dibuja una forma dada en la pizarra.
     * 
     * @param  referenceObject  un objeto para para usarlo como referencia de
     *      la forma y poder borrarla, etc.
     * @param  color            el color de la forma.
     * @param  shape            la forma que será pintada en la pizarra.
     */
    public void draw(Object referenceObject, String color, Shape shape)
    {
        objects.remove(referenceObject);   // si existía, se borra
        objects.add(referenceObject);      // se añade al final
        shapes.put(referenceObject, new ShapeDescription(shape, color));
        redraw();
    }
 
    /**
     * Borra la forma de la pizarra.
     * 
     * @param  referenceObject  el objeto referencia de la forma que deseamos
     *      borrar de la pizarra.
     */
    public void erase(Object referenceObject)
    {
        objects.remove(referenceObject);   // si existía, se borra
        shapes.remove(referenceObject);
        redraw();
    }

    /**
     * Establece el color con el que se pintará en la pizarra.
     * 
     * @param  newColor   el color deaseado para pintar.
     */
    public void setForegroundColor(String colorString)
    {
        if(colorString.equalsIgnoreCase("rojo")) {
            graphic.setColor(Color.red);
        }
        else if(colorString.equalsIgnoreCase("negro")) {
            graphic.setColor(Color.black);
        }
        else if(colorString.equalsIgnoreCase("gris")) {
            graphic.setColor(Color.gray);
        }
        else if(colorString.equalsIgnoreCase("azul")) {
            graphic.setColor(Color.blue);
        }
        else if(colorString.equalsIgnoreCase("amarillo")) {
            graphic.setColor(Color.yellow);
        }
        else if(colorString.equalsIgnoreCase("verde")) {
            graphic.setColor(Color.green);
        }
        else if(colorString.equalsIgnoreCase("morado")) {
            graphic.setColor(Color.magenta);
        }
        else if(colorString.equalsIgnoreCase("blanco")) {
            graphic.setColor(Color.white);
        }
        else {
            graphic.setColor(Color.black);
        }
    }

    /**
     * Redibuja todas las formas que actualmente se encuentran en la pizarra.
     */
    private void redraw()
    {
        erase();
        for(Object shape : objects) {
            shapes.get(shape).draw();
        }
        pizarra.repaint();
    }
       
    /**
     * Borra la pizarra al completo (no repinta).
     */
    private void erase()
    {
        Color original = graphic.getColor();
        graphic.setColor(backgroundColor);
        Dimension size = pizarra.getSize();
        graphic.fill(new Rectangle(0, 0, size.width, size.height));
        graphic.setColor(original);
    }


    /************************************************************************
     * Clase Interna PizarraPane - el componente que representa la pizarra
     * contenida en la ventana. Es un JPanel con las características añadidas
     *  de refrescar la imagen dibujada en él y scroll automático.
     */
    private class PizarraPane extends JPanel
    {
        private Image image, img_ant;
        
        public void paintComponent(Graphics g)
        {
            // Si se redimensiona la ventana debemos
            // redimensionar el área de la pizarra
            Dimension size  = this.getSize();
            
            if ( size.width > pizarraImage.getWidth(null) ||
                 size.getHeight() > pizarraImage.getHeight(null) ) {
            
                // Creamos una copia de la imagen que se pinta en la pizarra
                Image imageAux = this.createImage(pizarraImage.getWidth(null), 
                        pizarraImage.getHeight(null));
                Graphics2D g2dAux = (Graphics2D) imageAux.getGraphics();
                g2dAux.drawImage(pizarraImage, 0, 0, null);
                g2dAux.dispose();
                   
                // Redimensionamos la imagen que se pinta en la pizarra
                pizarraImage = this.createImage(size.width, size.height);
                this.revalidate();
                       
                graphic = (Graphics2D)pizarraImage.getGraphics();
                // Pintamos la pizarra de blanco
                graphic.setColor(Color.white);
                graphic.fillRect(0, 0, size.width, size.height);
            
                // Pintamos la imagen que habia antes del redimensionado
                graphic.drawImage(imageAux, 0, 0, null);
                     
            }
            
            g.drawImage(pizarraImage, 0, 0, null);
        }
        
    }
    
    /************************************************************************
     * Clase Interna ShapeDescription - Representa las formas que serán
     * pintadas en la pizarra.
     */
    private class ShapeDescription
    {
        private Shape shape;
        private String colorString;

        public ShapeDescription(Shape shape, String color)
        {
            this.shape = shape;
            colorString = color;
        }

        public void draw()
        {    
            Dimension size  = pizarra.getSize();
            Rectangle r = shape.getBounds();
     
            boolean changed = false;

            int newWidth = (r.x + r.width + MARGEN_SCROLL);
            if (newWidth > size.width) {
                size.width = newWidth;
                changed = true;
            }
            int newHeight = (r.y + r.height + MARGEN_SCROLL);
            if (newHeight > size.height) {
                size.height = newHeight;
                changed = true;
            }
            
            if (changed) {
                
                // Creamos una copia de la imagen que se pinta en la pizarra
                Image imageAux = pizarra.createImage(pizarraImage.getWidth(null), 
                        pizarraImage.getHeight(null));
                Graphics2D g2dAux = (Graphics2D) imageAux.getGraphics();
                g2dAux.drawImage(pizarraImage, 0, 0, null);
                g2dAux.dispose();
                
                // Redimensionamos la pizarra
                pizarra.setPreferredSize(size);
                
                // Redimensionamos la imagen que se pinta en la pizarra
                pizarraImage = pizarra.createImage(size.width, size.height);
                pizarra.revalidate();
                       
                graphic = (Graphics2D)pizarraImage.getGraphics();
                // Pintamos la pizarra de blanco
                graphic.setColor(Color.white);
                graphic.fillRect(0, 0, size.width, size.height);
            
                // Pintamos la imagen que habia antes del redimensionado
                graphic.drawImage(imageAux, 0, 0, null);
                
            }
            
            // Pintamos la figura
            setForegroundColor(colorString);
            graphic.fill(shape);
            
             // Movemos el scroll para que se vea la figura
             // Esto al final, porque antes de centrar el scroll debemos
             // haber redimiensionado el area de trabajo, debido a la
             // posible modificaci�n de su tama�o y el consiguiente
             // aumento la barra de scroll, que no estaria disponible
             // si hiciesemos el centrado antes del redimensionado
             r.setSize(r.width + MARGEN_SCROLL,
                r.height +  MARGEN_SCROLL);
             pizarra.scrollRectToVisible(r);
            
        }
        
    }
    
}
