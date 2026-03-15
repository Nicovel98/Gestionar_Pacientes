package controller;

import model.Paciente;
import model.PacienteDAO;
import model.ListaEnlazadaPacientes;
import view.VentanaPrincipal;
import javax.swing.JOptionPane;
import java.util.List;

public class PacienteController {
    private VentanaPrincipal vista;
    private PacienteDAO dao;
    private ListaEnlazadaPacientes listaEnlazada;

    public PacienteController(VentanaPrincipal vista, PacienteDAO dao) {
        this.vista = vista;
        this.dao = dao;
        this.listaEnlazada = new ListaEnlazadaPacientes();

        // Cargar datos iniciales
        refrescarDesdeDB();

        // Eventos de Botones y Menús
        this.vista.btnGuardar.addActionListener(e -> accionGuardar());
        this.vista.btnLimpiar.addActionListener(e -> accionLimpiar());
        this.vista.btnBuscar.addActionListener(e -> accionBuscar());
        this.vista.btnEliminar.addActionListener(e -> accionEliminar());
    }

    private void accionGuardar() {
        try {
            int id = Integer.parseInt(vista.txtId.getText());
            String nombre = vista.txtNombre.getText();
            int edad = Integer.parseInt(vista.txtEdad.getText());
            String clinica = vista.txtClinica.getText();

            Paciente p = new Paciente(id, nombre, edad, clinica);
            dao.insertar(p); // DB
            listaEnlazada.agregar(p); // Lista Enlazada

            actualizarTablaUI();
            limpiarCampos();
            vista.lblEstado.setText("✅ Paciente registrado con éxito en memoria y DB.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "❌ Error: " + ex.getMessage());
            vista.lblEstado.setText("❌ Error al registrar paciente.");
        }
    }

    private void accionBuscar() {
        String input = JOptionPane.showInputDialog(vista, "Ingrese el ID del paciente:");
        if (input != null && !input.isEmpty()) {
            int id = Integer.parseInt(input);
            // Requerimiento: Buscar en la estructura de datos (Lista Enlazada)
            Paciente encontrado = listaEnlazada.buscar(id);

            if (encontrado != null) {
                JOptionPane.showMessageDialog(vista, "🔍 Paciente Encontrado:\n" +
                        "Nombre: " + encontrado.getNombre() + "\nClínica: " + encontrado.getClinica());
            } else {
                JOptionPane.showMessageDialog(vista, "⚠️ No existe un paciente con ese ID.");
            }
        }
    }

    private void accionEliminar() {
        int fila = vista.tabla.getSelectedRow();
        if (fila != -1) {
            int id = (int) vista.modelo.getValueAt(fila, 0);
            int confirm = JOptionPane.showConfirmDialog(vista, "¿Seguro que desea eliminar al paciente " + id + "?");

            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    dao.eliminar(id); // DB
                    listaEnlazada.eliminar(id); // Lista Enlazada
                    actualizarTablaUI();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(vista, "Error al eliminar.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(vista, "Seleccione un paciente de la tabla primero.");
        }
    }

    private void actualizarTablaUI() {
        vista.modelo.setRowCount(0);
        for (Paciente p : listaEnlazada.obtenerLista()) {
            vista.modelo.addRow(new Object[] { p.getId(), p.getNombre(), p.getEdad(), p.getClinica() });
        }
    }

    private void refrescarDesdeDB() {
        try {
            for (Paciente p : dao.listar()) {
                listaEnlazada.agregar(p);
            }
            actualizarTablaUI();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void accionLimpiar() {
        limpiarCampos();
        vista.lblEstado.setText("Formulario limpiado. Listo para nuevo registro.");
    }

    private void limpiarCampos() {
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtEdad.setText("");
        vista.txtClinica.setText("");
    }
}
