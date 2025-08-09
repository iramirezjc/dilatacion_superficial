package interfaz;

import calculosDilatacion.CalcularDilatacion;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.DecimalFormat;
import objetos.Placa;

/**
 *
 * @author Ignacio
 */
public class DilatacionSuperficialEvent implements ActionListener, ItemListener {
    CalcularDilatacion calcular;
    DecimalFormat formato;
    DilatacionSuperficial gui;
    Placa discoInicial;
    Placa discoFinal;
    
    public DilatacionSuperficialEvent(DilatacionSuperficial obj) {
        gui = obj;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        calcular = new CalcularDilatacion();
        formato = new DecimalFormat("#.####");
        discoInicial = new Placa();
        discoFinal = new Placa();
        
        if (!DilatacionSuperficial.validarInput(gui.temp_inicial.getText()) || 
            !DilatacionSuperficial.validarInput(gui.temp_final.getText()) || 
            !DilatacionSuperficial.validarInput(gui.area_inicial.getText())) {
                gui.resultados.setText("Algún dato de los campos no es válido\nLos campos no pueden estar vacios");
                return;
        }
        calcular.setCoeficienteDilatacionSuperficial(calcular.obtenerCoeficiente(gui.materiales.getSelectedItem().toString()));
        calcular.setTemperaturaIncial(Double.parseDouble(gui.temp_inicial.getText()));
        calcular.setTemperaturaFinal(Double.parseDouble(gui.temp_final.getText()));
        calcular.setAreaInicial(Double.parseDouble(gui.area_inicial.getText()));
        calcular.setAreaFinal();
        
        String salida = " El area final es: " + formato.format(calcular.getAreaFinal()) + " m^2" + "\n\n" 
                + "\n Material: " + gui.materiales.getSelectedItem().toString()
                + "\n El area inicial: " + calcular.getAreaInicial() + " mm^2" + "\n"
                + " Temperatura inicial: " + calcular.getTemperaturaIncial() + " °C" + "\n"
                + " Temperatura final: " + calcular.getTemperaturaFinal() + " °C" + "\n"
                + " Coeficiente de dilatación del material: " + calcular.getCoeficienteDilatacionSuperficial() + " °C" + "\n";

        gui.resultados.setText(salida);
        
        discoInicial.setColorPlaca(discoInicial.AsignaColor(gui.materiales.getSelectedItem().toString()));
        gui.areaDibujos.dibujarPlacaInicial(calcular.getAreaInicial(), discoInicial.getColorPlaca());
        
        Color color = new Color(184, 41, 40);
        discoFinal.setColorPlaca(color);
        gui.areaDibujos.dibujarPlacaFinal(calcular.getAreaFinal(), discoFinal.getColorPlaca());
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (gui.materiales.getSelectedIndex() == 0) {
            gui.calcular.setEnabled(false);
            return;
        }
        gui.temp_inicial.setEnabled(true);
        gui.temp_final.setEnabled(true);
        gui.area_inicial.setEnabled(true);
        gui.calcular.setEnabled(true);
    }
    
}
