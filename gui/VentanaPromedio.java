package gui;


import javax.swing.*;

import clases.ModeloDatos;
import clases.Procesos;
import entidades.Estudiante;

import java.awt.*;
import java.awt.event.*;

public class VentanaPromedio extends JFrame implements ActionListener {

    private JTextField txtNombre, txtMateria, txtNota1, txtNota2, txtNota3;
    private JButton btnCalcular, btnLimpiar, btnLista;
    private JLabel lblResultado;
    private JTextArea area;

    private Procesos misProcesos;
    private ModeloDatos modelo;

    public VentanaPromedio() {

        setTitle("Promedio estudiantes");
        setSize(700,500);
        setLayout(null);
        setLocationRelativeTo(null);

        misProcesos = new Procesos();
        modelo = new ModeloDatos();

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20,20,80,25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(100,20,150,25);
        add(txtNombre);

        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setBounds(300,20,80,25);
        add(lblMateria);

        txtMateria = new JTextField();
        txtMateria.setBounds(380,20,150,25);
        add(txtMateria);

        txtNota1 = new JTextField();
        txtNota1.setBounds(100,70,80,25);
        add(txtNota1);

        txtNota2 = new JTextField();
        txtNota2.setBounds(200,70,80,25);
        add(txtNota2);

        txtNota3 = new JTextField();
        txtNota3.setBounds(300,70,80,25);
        add(txtNota3);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(100,120,120,30);
        btnCalcular.addActionListener(this);
        add(btnCalcular);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(250,120,120,30);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);

        btnLista = new JButton("Ver Lista");
        btnLista.setBounds(400,120,120,30);
        btnLista.addActionListener(this);
        add(btnLista);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(20,170,600,25);
        add(lblResultado);

        area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(20,210,640,220);
        add(scroll);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==btnCalcular){
            calcular();
        }

        if(e.getSource()==btnLimpiar){
            limpiar();
        }

        if(e.getSource()==btnLista){
            area.setText(modelo.imprimirListaEstudiantes());
        }
    }

    private void calcular() {

        try {

            Estudiante est = new Estudiante();

            est.setNombre(txtNombre.getText());
            est.setMateria(txtMateria.getText());
            est.setNota1(Double.parseDouble(txtNota1.getText()));
            est.setNota2(Double.parseDouble(txtNota2.getText()));
            est.setNota3(Double.parseDouble(txtNota3.getText()));

            double promedio = misProcesos.calcularPromedio(est);
            est.setPromedio(promedio);

            if(promedio!=-1){

                modelo.registrarEstudiante(est);

                lblResultado.setText(
                        "Hola "+est.getNombre()+" su promedio es "+promedio);

                if(promedio < 3.5){
                    lblResultado.setForeground(Color.RED);
                }else{
                    lblResultado.setForeground(Color.BLUE);
                }

            }else{
                lblResultado.setText("Notas inválidas (0 a 5)");
                lblResultado.setForeground(Color.RED);
            }

        } catch(Exception ex){
            lblResultado.setText("Error en datos");
            lblResultado.setForeground(Color.RED);
        }
    }

    private void limpiar() {

        txtNombre.setText("");
        txtMateria.setText("");
        txtNota1.setText("");
        txtNota2.setText("");
        txtNota3.setText("");
        lblResultado.setText("Resultado:");
        area.setText("");
    }
}