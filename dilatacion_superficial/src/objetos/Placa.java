package objetos;

import java.awt.Color;

/**
 *
 * @author Ignacio
 */
public class Placa {
    private double area;
    Color colorPlaca;
    
    public Color AsignaColor(String material) {
        switch (material) {
            case "Acero" -> { 
                Color acero = new Color(70, 130, 180);
                return acero;
            } 
            case "Aluminio" -> {
                Color aluminio = new Color(165, 165, 165);
                return aluminio;
            } 
            case "Cobre" -> {
                Color cobre = new Color(203, 109, 81);
                return cobre;
            } 
            case "Hierro" -> {
                Color hierro = new Color(067, 075, 77);
                return hierro;
            } 
            case "Laton" -> {
                Color laton = new Color(169, 153, 77);
                return laton;
            } 
            case "Plata" -> {
                Color plata = new Color(192, 192, 192);
                return plata;
            } 
            case "Plomo" -> {
                Color plomo = new Color(85, 85, 85);
                return plomo;
            } 
            case "Niquel" -> {
                Color niquel = new Color(181, 182, 181);
                return niquel;
            }
            case "Vidrio" -> {
                Color vidrio = new Color(215, 215, 215);
                return vidrio;
            }
            default -> {
                return Color.BLACK;
            }
        }
    }
    public double getArea() {
        return area;
    }
    public Color getColorPlaca() {
        return colorPlaca;
    }
    public void setArea(double area) {
        this.area = area;
    }
    public void setColorPlaca(Color colorPlaca) {
        this.colorPlaca = colorPlaca;
    }
    
    public double getDiametroDesdeArea() {
        return 2 * Math.sqrt(getArea() / Math.PI); // área debe estar en m^2 o escalada
    }
}
