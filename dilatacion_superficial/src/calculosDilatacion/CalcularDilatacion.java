package calculosDilatacion;

/**
 *
 * @author Ignacio
 */
public class CalcularDilatacion {
    private double areaInicial;
    private double areaFinal;
    private double temperaturaIncial;
    private double temperaturaFinal;
    private double coeficienteDilatacionSuperficial;
    
    public double obtenerCoeficiente(String material) {
        return switch (material) {
            case "Acero" -> 11e-6;
            case "Aluminio" -> 23e-6;
            case "Cobre" -> 17e-6;
            case "Hierro" -> 12e-6;
            case "Laton" -> 18e-6;
            case "Plata" -> 19e-6;
            case "Plomo" -> 29e-6;
            case "Niquel" -> 13e-6;
            case "Vidrio" -> 9e-6;
            default -> 0.0;
        };
    }

    public double getAreaInicial() {
        return areaInicial;
    }

    public double getAreaFinal() {
        return areaFinal;
    }

    public double getTemperaturaIncial() {
        return temperaturaIncial;
    }

    public double getTemperaturaFinal() {
        return temperaturaFinal;
    }

    public double getCoeficienteDilatacionSuperficial() {
        return coeficienteDilatacionSuperficial;
    }

    public void setAreaInicial(double areaInicial) {
        this.areaInicial = areaInicial;
    }

    public void setAreaFinal() {
        this.areaFinal = getAreaInicial() * (1 + getCoeficienteDilatacionSuperficial() * (getTemperaturaFinal() - getTemperaturaIncial()));
    }

    public void setTemperaturaIncial(double temperaturaIncial) {
        this.temperaturaIncial = temperaturaIncial;
    }

    public void setTemperaturaFinal(double temperaturaFinal) {
        this.temperaturaFinal = temperaturaFinal;
    }

    public void setCoeficienteDilatacionSuperficial(double coeficienteDilatacionSuperficial) {
        this.coeficienteDilatacionSuperficial = (coeficienteDilatacionSuperficial * 2);
    }
}
