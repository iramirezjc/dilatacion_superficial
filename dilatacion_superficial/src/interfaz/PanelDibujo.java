package interfaz;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;
import objetos.Placa;

/**
 *
 * @author Ignacio
 */
public class PanelDibujo extends JPanel {
    Placa disco = new Placa();
    Placa disco2 = new Placa();
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Color colorFondo = new Color(220, 220, 220);
        Graphics2D graficos = (Graphics2D)g;
        Rectangle2D rectanguloFondo = new Rectangle2D.Float(30, 30, 600, 400);
        graficos.setColor(colorFondo);
        graficos.fill(rectanguloFondo);
        
        double diametro = (disco.getDiametroDesdeArea() * 100);
        graficos.setColor(disco.getColorPlaca());
        graficos.fill(new Ellipse2D.Double(32, 100, diametro, diametro));
        diametro = (disco2.getDiametroDesdeArea() * 100);
        Color color = new Color(184, 41, 40);
        graficos.setColor(color);
        graficos.fill(new Ellipse2D.Double(350, 100, diametro, diametro));
        
        graficos.setColor(Color.BLACK);
        graficos.drawString("Área Inicial: " + disco.getArea(), 110, 50);
        graficos.drawString("Área Final: " + disco2.getArea(), 410, 50);
    }
    
    public void dibujarPlacaInicial(double area, Color color) {
        disco.setArea(area);
        disco.setColorPlaca(color);
        repaint();
    }
    public void dibujarPlacaFinal(double area, Color color) {
        disco2.setArea(area);
        disco2.setColorPlaca(color);
        repaint();
    }
}
