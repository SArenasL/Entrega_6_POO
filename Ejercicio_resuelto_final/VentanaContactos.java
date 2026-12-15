
package com.mycompany.actividad_final;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTabbedPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class VentanaContactos extends JFrame {

    private final ArchivoContactos archivoContactos;

    private final JTextField campoNombreCrear;
    private final JTextField campoTelefonoCrear;

    private final JTextField campoNombreActualizar;
    private final JTextField campoTelefonoActualizar;

    private final DefaultTableModel modeloLectura;
    private final JTable tablaLectura;

    private final DefaultTableModel modeloEliminar;
    private final JTable tablaEliminar;

    private final DefaultTableModel modeloActualizar;
    private final JTable tablaActualizar;

    private String nombreSeleccionado;

    public VentanaContactos() {

        archivoContactos = new ArchivoContactos();

        setTitle("Manejo de archivos - operaciones CRUD");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JTabbedPane pestañas = new JTabbedPane();

        campoNombreCrear = new JTextField(20);
        campoTelefonoCrear = new JTextField(20);

        campoNombreActualizar = new JTextField(20);
        campoTelefonoActualizar = new JTextField(20);

        modeloLectura = crearModelo();
        tablaLectura = new JTable(modeloLectura);

        modeloEliminar = crearModelo();
        tablaEliminar = new JTable(modeloEliminar);

        modeloActualizar = crearModelo();
        tablaActualizar = new JTable(modeloActualizar);

        configurarTabla(tablaLectura);
        configurarTabla(tablaEliminar);
        configurarTabla(tablaActualizar);

        pestañas.addTab("Create", crearPanelCrear());
        pestañas.addTab("Read", crearPanelRead());
        pestañas.addTab("Update", crearPanelActualizar());
        pestañas.addTab("Delete", crearPanelEliminar());

        add(pestañas, BorderLayout.CENTER);
    }

    private DefaultTableModel crearModelo() {

        return new DefaultTableModel(
                new Object[]{"Nombre", "Teléfono"}, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    private void configurarTabla(JTable tabla) {
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private JPanel crearPanelCrear() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel formulario = new JPanel(new GridLayout(2, 2, 10, 10));

        formulario.add(new JLabel("Nombre:"));
        formulario.add(campoNombreCrear);

        formulario.add(new JLabel("Teléfono:"));
        formulario.add(campoTelefonoCrear);

        JButton botonCrear = new JButton("Create");

        botonCrear.addActionListener(e -> crearContacto());

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(botonCrear);

        panel.add(formulario, BorderLayout.NORTH);
        panel.add(botones, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelRead() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JButton botonLeer = new JButton("Read");

        botonLeer.addActionListener(e -> cargarContactos(modeloLectura));

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(botonLeer);

        panel.add(botones, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaLectura), BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelActualizar() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel formulario = new JPanel(new GridLayout(2, 2, 10, 10));

        formulario.add(new JLabel("Nombre:"));
        formulario.add(campoNombreActualizar);

        formulario.add(new JLabel("Teléfono:"));
        formulario.add(campoTelefonoActualizar);

        JButton botonLeerActualizar = new JButton("Read");
        JButton botonActualizar = new JButton("Update");

        botonLeerActualizar.addActionListener(e -> {
            nombreSeleccionado = null;
            campoNombreActualizar.setText("");
            campoTelefonoActualizar.setText("");
            cargarContactos(modeloActualizar);
        });

        botonActualizar.addActionListener(e -> actualizarContacto());

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(botonLeerActualizar);
        botones.add(botonActualizar);

        tablaActualizar.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tablaActualizar.getSelectedRow() != -1) {

                int fila = tablaActualizar.getSelectedRow();

                nombreSeleccionado =
                        modeloActualizar.getValueAt(fila, 0).toString();

                campoNombreActualizar.setText(nombreSeleccionado);

                campoTelefonoActualizar.setText(
                        modeloActualizar.getValueAt(fila, 1).toString());
            }
        });

        panel.add(new JScrollPane(tablaActualizar), BorderLayout.CENTER);
        panel.add(formulario, BorderLayout.NORTH);
        panel.add(botones, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelEliminar() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JButton botonLeerEliminar = new JButton("Read");
        JButton botonEliminar = new JButton("Delete");

        botonLeerEliminar.addActionListener(e -> {
            nombreSeleccionado = null;
            cargarContactos(modeloEliminar);
        });

        botonEliminar.addActionListener(e -> eliminarContacto());

        tablaEliminar.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tablaEliminar.getSelectedRow() != -1) {

                int fila = tablaEliminar.getSelectedRow();

                nombreSeleccionado =
                        modeloEliminar.getValueAt(fila, 0).toString();
            }
        });

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(botonLeerEliminar);
        botones.add(botonEliminar);

        panel.add(new JScrollPane(tablaEliminar), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);

        return panel;
    }

    private void crearContacto() {

        try {

            Contacto nuevo = new Contacto(
                    campoNombreCrear.getText(),
                    campoTelefonoCrear.getText()
            );

            archivoContactos.crear(nuevo);

            mostrarMensaje("Contacto registrado correctamente.");

            campoNombreCrear.setText("");
            campoTelefonoCrear.setText("");

        } catch (IllegalArgumentException ex) {

            mostrarError(ex.getMessage());

        } catch (IOException ex) {

            mostrarError("Error al guardar: " + ex.getMessage());
        }
    }

    private void cargarContactos(DefaultTableModel modelo) {

        try {

            modelo.setRowCount(0);

            List<Contacto> contactos = archivoContactos.leerTodos();

            for (Contacto contacto : contactos) {

                modelo.addRow(new Object[]{
                    contacto.getNombre(),
                    contacto.getTelefono()
                });
            }

            if (contactos.isEmpty()) {
                mostrarMensaje("No hay contactos registrados.");
            }

        } catch (IOException ex) {

            mostrarError("Error al leer el archivo: " + ex.getMessage());
        }
    }

    private void actualizarContacto() {

        if (nombreSeleccionado == null) {
            mostrarError("Seleccione un contacto de la tabla.");
            return;
        }

        try {

            Contacto actualizado = new Contacto(
                    campoNombreActualizar.getText(),
                    campoTelefonoActualizar.getText()
            );

            archivoContactos.actualizar(nombreSeleccionado, actualizado);

            mostrarMensaje("Contacto actualizado correctamente.");

            nombreSeleccionado = null;
            campoNombreActualizar.setText("");
            campoTelefonoActualizar.setText("");

            cargarContactos(modeloActualizar);

        } catch (IllegalArgumentException | IllegalStateException ex) {

            mostrarError(ex.getMessage());

        } catch (IOException ex) {

            mostrarError("Error al actualizar: " + ex.getMessage());
        }
    }

    private void eliminarContacto() {

        if (nombreSeleccionado == null) {
            mostrarError("Seleccione un contacto de la tabla.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Desea eliminar el contacto seleccionado?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION) {

            try {

                archivoContactos.eliminar(nombreSeleccionado);

                mostrarMensaje("Contacto eliminado correctamente.");

                nombreSeleccionado = null;

                cargarContactos(modeloEliminar);

            } catch (IllegalStateException ex) {

                mostrarError(ex.getMessage());

            } catch (IOException ex) {

                mostrarError("Error al eliminar: " + ex.getMessage());
            }
        }
    }

    private void mostrarMensaje(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Información",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void mostrarError(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
