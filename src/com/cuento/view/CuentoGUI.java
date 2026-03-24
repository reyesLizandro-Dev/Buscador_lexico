package com.cuento.view;

import com.cuento.controller.Controlador;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CuentoGUI extends JFrame{

    private JTextArea texto;
    private JTextArea resultado;
    private Controlador controlador;

    public CuentoGUI(){
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            System.err.println("No se pudo cargar el tema");
        }

        controlador = new Controlador();
        setTitle("Buscador Léxico");
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana en la pantalla
        setLayout(null);

        // Color de fondo de la ventana
        getContentPane().setBackground(new Color(245, 245, 245));

        // Estilo de fuente común
        Font fuenteModerna = new Font("Segoe UI", Font.PLAIN, 14);
        Font fuenteBotones = new Font("Segoe UI", Font.BOLD, 13);

        // --- Campo de texto (Entrada) ---
        texto = new JTextArea();
        texto.setFont(fuenteModerna);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setBorder(new EmptyBorder(10, 10, 10, 10)); // Margen interno para que el texto no pegue al borde

        JScrollPane scrollTexto = new JScrollPane(texto);
        scrollTexto.setBounds(20, 40, 460, 550);
        scrollTexto.setBorder(BorderFactory.createTitledBorder("Texto de Entrada")); // Título elegante
        add(scrollTexto);

        // --- Campo de resultado (Salida) ---
        resultado = new JTextArea();
        resultado.setFont(fuenteModerna);
        resultado.setBackground(new Color(230, 235, 240)); // Un tono azulado muy tenue para diferenciarlo
        resultado.setLineWrap(true);
        resultado.setWrapStyleWord(true);
        resultado.setEditable(false);
        resultado.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollResultado = new JScrollPane(resultado);
        scrollResultado.setBounds(500, 40, 460, 550);
        scrollResultado.setBorder(BorderFactory.createTitledBorder("Análisis de Resultados"));
        add(scrollResultado);

        // --- Botón de Resultado (Principal) ---
        JButton botonRes = new JButton("Analizar Texto");
        botonRes.setBounds(330, 620, 150, 45);
        botonRes.setFont(fuenteBotones);
        botonRes.setBackground(new Color(0, 122, 255)); // Azul moderno
        botonRes.setForeground(Color.black); // Texto blanco
        botonRes.setFocusPainted(false); // Quita el cuadro de enfoque feo
        add(botonRes);

        // --- Botón de Limpiar ---
        JButton botonLim = new JButton("Limpiar");
        botonLim.setBounds(500, 620, 150, 45);
        botonLim.setFont(fuenteBotones);
        botonLim.setBackground(new Color(220, 53, 69)); // Rojo suave
        botonLim.setForeground(Color.black);
        botonLim.setFocusPainted(false);
        add(botonLim);

        //Evento de boton resultado
        botonRes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarResultado();
            }
        });

        //Evento de boton limpiar
        botonLim.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                texto.setText("");
                resultado.setText("");
            }
        });

        setVisible(true);
    }

    private void mostrarResultado(){
        try{
            String cuento = texto.getText();

            if (cuento == null || cuento.isEmpty()){
                JOptionPane.showMessageDialog(this, "Igresa un texto primero");
                return;
            }

            String res = controlador.leer(cuento);

            resultado.setText(res);

        } catch (Exception e){
            JOptionPane.showMessageDialog(this,"Error: ingreas texto valido");
        }
    }
}
