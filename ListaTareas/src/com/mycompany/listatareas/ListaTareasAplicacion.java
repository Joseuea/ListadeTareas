package com.mycompany.listatareas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Clase principal de la aplicacion
public class ListaTareasAplicacion extends JFrame {

    private DefaultListModel<String> modeloLista; // Aquí guardamos las tareas
    private JList<String> listaTareas; // Lista visual de tareas
    private JTextField campoTexto; // Donde se escribe la tarea
    private JButton btnAgregar, btnCompletar, btnEliminar; // Botones de acción

    public ListaTareasAplicacion() {
        super("Lista de Tareas - Aplicacion Básica"); // Título de la ventana

        // --- Modelo y lista ---
        modeloLista = new DefaultListModel<>();
        listaTareas = new JList<>(modeloLista);

        // Render para marcar tareas completadas con tachado
        listaTareas.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                String tarea = value.toString();

                // Si empieza con "[OK]" la mostramos tachada
                if (tarea.startsWith("[OK]")) {
                    label.setText("<html><strike>" + tarea.substring(4) + "</strike></html>");
                    label.setForeground(Color.GRAY);
                }
                return label;
            }
        });

        JScrollPane scrollPane = new JScrollPane(listaTareas);

        // --- Entrada de texto ---
        campoTexto = new JTextField();
        campoTexto.addActionListener(e -> agregarTarea()); // Enter agrega tarea

        // --- Botones ---
        btnAgregar = new JButton("Añadir Tarea");
        btnCompletar = new JButton("Marcar como Completada");
        btnEliminar = new JButton("Eliminar Tarea");

        // Eventos botones
        btnAgregar.addActionListener(e -> agregarTarea());
        btnCompletar.addActionListener(e -> marcarCompletada());
        btnEliminar.addActionListener(e -> eliminarTarea());

        // --- Layout ---
        JPanel panelEntrada = new JPanel(new BorderLayout());
        panelEntrada.add(new JLabel("Nueva tarea:"), BorderLayout.WEST);
        panelEntrada.add(campoTexto, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 5, 5));
        panelBotones.add(btnAgregar);
        panelBotones.add(btnCompletar);
        panelBotones.add(btnEliminar);

        // --- Armamos la ventana ---
        setLayout(new BorderLayout(10, 10));
        add(panelEntrada, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Configuracion de ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null); // Centrar
        setVisible(true);
    }

    // --- Métodos de la lógica ---
    private void agregarTarea() {
        String texto = campoTexto.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe una tarea primero", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        modeloLista.addElement(texto);
        campoTexto.setText("");
        campoTexto.requestFocus();
    }

    private void marcarCompletada() {
        int index = listaTareas.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una tarea primero", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String tarea = modeloLista.getElementAt(index);
        if (!tarea.startsWith("[OK]")) {
            modeloLista.set(index, "[OK] " + tarea);
        }
    }

    private void eliminarTarea() {
        int index = listaTareas.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una tarea primero", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar esta tarea?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            modeloLista.remove(index);
        }
    }

    // --- Main ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ListaTareasAplicacion());
    }
}
