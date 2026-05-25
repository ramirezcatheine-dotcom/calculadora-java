package Calcular; 

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calcular extends JFrame implements ActionListener {
    
    private final double TASA_DOLAR = 3800.0;

    private JTextField txtNum1, txtNum2, txtResultado;
    private JButton btnSumar, btnRestar, btnMultiplicar, btnDividir;
    private JButton btnCtoF, btnFtoC, btnUsdToCop, btnCopToUsd;
    private JLabel lblNum1, lblNum2, lblResultado;

    public Calcular() { 
       
        setTitle("Evaluación Parcial - Calculadora y Conversor Multi-operaciones");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new GridBagLayout()); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        lblNum1 = new JLabel("Valor 1 / Cantidad a Convertir:");
        lblNum2 = new JLabel("Valor 2 (Solo para Op. Matemáticas):");
        lblResultado = new JLabel("RESULTADO:");

        txtNum1 = new JTextField(15);
        txtNum2 = new JTextField(15);
        txtResultado = new JTextField(15);
        txtResultado.setEditable(false); 
        txtResultado.setFont(new Font("Arial", Font.BOLD, 14));
        txtResultado.setForeground(Color.BLUE);

        btnSumar = new JButton("Sumar (+)");
        btnRestar = new JButton("Restar (-)");
        btnMultiplicar = new JButton("Multiplicar (*)");
        btnDividir = new JButton("Dividir (/)");

        btnCtoF = new JButton("°C a °F");
        btnFtoC = new JButton("°F a °C");

        btnUsdToCop = new JButton("USD a COP");
        btnCopToUsd = new JButton("COP a USD");

        btnSumar.addActionListener(this);
        btnRestar.addActionListener(this);
        btnMultiplicar.addActionListener(this);
        btnDividir.addActionListener(this);
        btnCtoF.addActionListener(this);
        btnFtoC.addActionListener(this);
        btnUsdToCop.addActionListener(this);
        btnCopToUsd.addActionListener(this);

        gbc.gridx = 0; gbc.gridy = 0; add(lblNum1, gbc);
        gbc.gridx = 1; gbc.gridy = 0; add(txtNum1, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(lblNum2, gbc);
        gbc.gridx = 1; gbc.gridy = 1; add(txtNum2, gbc);

        JPanel panelMat = new JPanel(new GridLayout(1, 4, 5, 5));
        panelMat.setBorder(BorderFactory.createTitledBorder("Operaciones Matemáticas"));
        panelMat.add(btnSumar); panelMat.add(btnRestar);
        panelMat.add(btnMultiplicar); panelMat.add(btnDividir);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; add(panelMat, gbc);

        JPanel panelTemp = new JPanel(new GridLayout(1, 2, 5, 5));
        panelTemp.setBorder(BorderFactory.createTitledBorder("Conversión de Temperatura"));
        panelTemp.add(btnCtoF); panelTemp.add(btnFtoC);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; add(panelTemp, gbc);

        JPanel panelMoneda = new JPanel(new GridLayout(1, 2, 5, 5));
        panelMoneda.setBorder(BorderFactory.createTitledBorder("Conversión de Moneda (Tasa: $3800)"));
        panelMoneda.add(btnUsdToCop); panelMoneda.add(btnCopToUsd);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; add(panelMoneda, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 5; add(lblResultado, gbc);
        gbc.gridx = 1; gbc.gridy = 5; add(txtResultado, gbc);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();

        if (txtNum1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo 'Valor 1 / Cantidad' no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double valor1;
        try {
            valor1 = Double.parseDouble(txtNum1.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un número válido en el campo Valor 1 (no se admiten letras ni caracteres especiales).", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (origen == btnSumar || origen == btnRestar || origen == btnMultiplicar || origen == btnDividir) {
            
            if (txtNum2.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Para operaciones matemáticas, el 'Valor 2' es obligatorio.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double valor2;
            try {
                valor2 = Double.parseDouble(txtNum2.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese un número válido en el campo Valor 2.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double resultado = 0;

            if (origen == btnSumar) {
                resultado = valor1 + valor2;
            } else if (origen == btnRestar) {
                resultado = valor1 - valor2;
            } else if (origen == btnMultiplicar) {
                resultado = valor1 * valor2;
            } else if (origen == btnDividir) {
                
                if (valor2 == 0) {
                    JOptionPane.showMessageDialog(this, "Error crítico: No se permite la división por cero.", "Error Matemático", JOptionPane.ERROR_MESSAGE);
                    txtResultado.setText("Indefinido");
                    return;
                }
                resultado = valor1 / valor2;
            }
            
            txtResultado.setText(String.format("%.2f", resultado));
        }
        
        else if (origen == btnCtoF) {
            double fahrenheit = (valor1 * 9 / 5) + 32;
            txtResultado.setText(String.format("%.2f °F", fahrenheit));
        } else if (origen == btnFtoC) {
            double celsius = (valor1 - 32) * 5 / 9;
            txtResultado.setText(String.format("%.2f °C", celsius));
        }
        
        else if (origen == btnUsdToCop) {
            double cop = valor1 * TASA_DOLAR;
            txtResultado.setText(String.format("$%.2f COP", cop));
        } else if (origen == btnCopToUsd) {
            double usd = valor1 / TASA_DOLAR;
            txtResultado.setText(String.format("$%.2f USD", usd));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Calcular().setVisible(true); 
        });
    }
}
// Fin del programa de la calculadora