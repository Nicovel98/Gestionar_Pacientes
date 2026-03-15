package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    // Componentes de Formulario
    public JTextField txtId = new JTextField(10);
    public JTextField txtNombre = new JTextField(20);
    public JTextField txtEdad = new JTextField(5);
    public JTextField txtClinica = new JTextField(15);
    public JButton btnGuardar = new JButton("💾 Registrar Paciente");
    public JButton btnLimpiar = new JButton("🧹 Limpiar Formulario");
    public JButton btnBuscar = new JButton("🔍 Buscar Paciente");
    public JButton btnEliminar = new JButton("🗑️ Eliminar Paciente");

    // Tabla
    public DefaultTableModel modelo = new DefaultTableModel(new String[] { "ID", "Nombre", "Edad", "Clínica" }, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Hacer la tabla no editable
        }
    };
    public JTable tabla = new JTable(modelo);

    // Panel de Estado
    public JLabel lblEstado = new JLabel("Listo para registrar pacientes.");

    public VentanaPrincipal() {
        setTitle("🏥 Administración de Pacientes - MVC");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Estilo general (opcional)
        // try {
        // UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        // } catch (Exception e) {
        // // Ignorar
        // }

        // --- Panel Superior (Formulario) ---
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE, 2),
                "📝 Registro de Pacientes"));
        pnlForm.setBackground(new Color(240, 248, 255)); // Azul claro

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        pnlForm.add(new JLabel("🆔 Identificador (ID):"), gbc);
        gbc.gridx = 1;
        pnlForm.add(txtId, gbc);
        txtId.setToolTipText("Ingrese un ID único para el paciente");

        // Nombre
        gbc.gridx = 0;
        gbc.gridy = 1;
        pnlForm.add(new JLabel("👤 Nombre Completo:"), gbc);
        gbc.gridx = 1;
        pnlForm.add(txtNombre, gbc);
        txtNombre.setToolTipText("Ingrese el nombre completo del paciente");

        // Edad
        gbc.gridx = 0;
        gbc.gridy = 2;
        pnlForm.add(new JLabel("🎂 Edad:"), gbc);
        gbc.gridx = 1;
        pnlForm.add(txtEdad, gbc);
        txtEdad.setToolTipText("Ingrese la edad en años");

        // Clínica
        gbc.gridx = 0;
        gbc.gridy = 3;
        pnlForm.add(new JLabel("🏥 Clínica:"), gbc);
        gbc.gridx = 1;
        pnlForm.add(txtClinica, gbc);
        txtClinica.setToolTipText("Ingrese el nombre de la clínica");

        // Botones
        JPanel pnlBotones = new JPanel(new FlowLayout());
        btnGuardar.setBackground(new Color(34, 139, 34)); // Verde
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 12));
        btnGuardar.setToolTipText("Guardar el paciente en memoria y base de datos");

        btnLimpiar.setBackground(new Color(255, 165, 0)); // Naranja
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.setFont(new Font("Arial", Font.BOLD, 12));
        btnLimpiar.setToolTipText("Limpiar todos los campos del formulario");

        btnBuscar.setBackground(new Color(70, 130, 180)); // Azul acero
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFont(new Font("Arial", Font.BOLD, 12));
        btnBuscar.setToolTipText("Buscar un paciente por su ID");

        btnEliminar.setBackground(new Color(220, 20, 60)); // Rojo carmesí
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 12));
        btnEliminar.setToolTipText("Eliminar el paciente seleccionado en la tabla");

        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnLimpiar);
        pnlBotones.add(btnBuscar);
        pnlBotones.add(btnEliminar);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        pnlForm.add(pnlBotones, gbc);

        add(pnlForm, BorderLayout.NORTH);

        // --- Panel Central (Tabla) ---
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GREEN, 2),
                "📋 Lista Completa de Pacientes (Memoria & DB)"));
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setReorderingAllowed(false);
        add(scroll, BorderLayout.CENTER);

        // --- Panel Inferior (Estado) ---
        JPanel pnlEstado = new JPanel(new BorderLayout());
        pnlEstado.setBorder(BorderFactory.createLoweredBevelBorder());
        pnlEstado.add(lblEstado, BorderLayout.WEST);
        lblEstado.setFont(new Font("Arial", Font.ITALIC, 12));
        add(pnlEstado, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }
}