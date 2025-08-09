package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.*;

/**
 *
 * @author Ignacio
 */
public class DilatacionSuperficial extends JFrame {
    DilatacionSuperficialEvent eventos = new DilatacionSuperficialEvent(this);
    JPanel componentes;
    PanelDibujo areaDibujos;
    JPanel areaResultado;
    JButton calcular;
    JComboBox materiales;
    JTextField temp_inicial, temp_final, area_inicial;
    JLabel titulo, material, temp_inicio, temp_fin, area_inicio, resultado;
    JTextArea resultados;
    
    public DilatacionSuperficial() {
        super("Dilatacion Superficial");
        iniciarComponentes();
    }
    
    private void iniciarComponentes() {
        setSize(900, 720);
        setLayout(new BorderLayout());
        
        areaDibujos = new PanelDibujo();
        areaDibujos.setBackground(Color.white);
        add(areaDibujos, BorderLayout.CENTER);
        
        componentes = new JPanel();
        componentes.setBackground(Color.white);
        componentes.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        componentes.setLayout(new GridLayout(11, 1, 0, 10));
        titulo = new JLabel("Dilatación Superficial");
        titulo.setFont(new Font("Arial", Font.PLAIN, 20));
        material = new JLabel("Material:");
        String[] listaMateriales = {
            "Acero",    "Aluminio", "Cobre",
            "Hierro",   "Laton",    "Plata",
            "Plomo",    "Niquel",   "Vidrio"
        };
        materiales = new JComboBox<>();
        materiales.addItem("Selecciona una opción");
        for (String valor: listaMateriales)
            materiales.addItem(valor);
        temp_inicio = new JLabel("Temperatura inicial (°C):");
        temp_inicial = new JTextField(20);
        temp_inicial.setEnabled(false);
        temp_fin = new JLabel("Temperatura Final (°C):");
        temp_final = new JTextField(20);
        temp_final.setEnabled(false);
        area_inicio = new JLabel("Area Inicial en m^2");
        area_inicial = new JTextField(20);
        area_inicial.setEnabled(false);
        calcular = new JButton("Calcular");
        calcular.setEnabled(false);
        
        componentes.add(titulo);
        componentes.add(material);
        componentes.add(materiales);
        componentes.add(temp_inicio);
        componentes.add(temp_inicial);
        componentes.add(temp_fin);
        componentes.add(temp_final);
        componentes.add(area_inicio);
        componentes.add(area_inicial);
        componentes.add(calcular);
        add(componentes, BorderLayout.EAST);
        
        areaResultado = new JPanel();
        areaResultado.setBackground(Color.white);
        areaResultado.setBorder(BorderFactory.createEmptyBorder(10, 20, 40, 20));
        areaResultado.setLayout(new FlowLayout(FlowLayout.LEFT));
        resultado = new JLabel("Resultado");
        resultados = new JTextArea(10, 83);
        resultados.setBorder(BorderFactory.createBevelBorder(WIDTH, Color.black, Color.black));
        
        areaResultado.add(resultado);
        areaResultado.add(resultados);
        add(areaResultado, BorderLayout.SOUTH);
        
        //Listeners
        materiales.addItemListener(eventos);
        calcular.addActionListener(eventos);
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public static boolean validarInput(String valor) {
        return valor.matches("^-?[0-9]+([.][0-9]{0,2})?$");
    }
}
