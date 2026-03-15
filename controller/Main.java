package controller;

import view.VentanaPrincipal;

import javax.swing.JOptionPane;

import model.PacienteDAO;

public class Main {
    public static void main(String[] args) {
        try {
            VentanaPrincipal v = new VentanaPrincipal();
            PacienteDAO m = new PacienteDAO();
            new PacienteController(v, m);
            v.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
        }
    }
}
