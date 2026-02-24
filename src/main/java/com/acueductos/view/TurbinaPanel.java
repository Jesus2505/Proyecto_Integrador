package com.acueductos.view;

import com.acueductos.model.Turbina;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class TurbinaPanel extends JPanel {
    private JTable turbinasTable;
    private DefaultTableModel tableModel;
    private JButton addBtn;
    private JButton editBtn;
    private JButton deleteBtn;
    private JButton refreshBtn;

    private JTextField codigoField;
    private JComboBox<String> estadoCombo;
    private JComboBox<String> eficienciaCombo;

    public TurbinaPanel() {
        initializeComponents();
        setupLayout();
        setupListeners();
    }

    private void initializeComponents() {
        // Table
        String[] columnNames = {"ID", "Código Serie", "Estado", "Eficiencia"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        turbinasTable = new JTable(tableModel);
        turbinasTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Buttons
        addBtn = new JButton("Agregar");
        editBtn = new JButton("Editar");
        deleteBtn = new JButton("Eliminar");
        refreshBtn = new JButton("Actualizar");

        // Form fields
        codigoField = new JTextField(20);
        estadoCombo = new JComboBox<>(new String[]{"operativo", "mantenimiento", "fuera_de_servicio"});
        eficienciaCombo = new JComboBox<>(new String[]{"alta", "media", "baja"});
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Lista de Turbinas"));
        tablePanel.add(new JScrollPane(turbinasTable), BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);
        tablePanel.add(buttonPanel, BorderLayout.SOUTH);

        add(tablePanel, BorderLayout.CENTER);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Detalles de la Turbina"));
        formPanel.setPreferredSize(new Dimension(400, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Código Serie:"), gbc);
        gbc.gridx = 1;
        formPanel.add(codigoField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 1;
        formPanel.add(estadoCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Eficiencia:"), gbc);
        gbc.gridx = 1;
        formPanel.add(eficienciaCombo, gbc);

        add(formPanel, BorderLayout.EAST);
    }

    private void setupListeners() {
        // Handled by controller
    }

    public void updateTable(ArrayList<Turbina> turbinas) {
        tableModel.setRowCount(0);
        for (int i = 0; i < turbinas.size(); i++) {
            Turbina turbina = turbinas.get(i);
            Object[] row = {
                turbina.getId(),
                turbina.getCodigoSerie(),
                turbina.getEstado(),
                turbina.getEficiencia()
            };
            tableModel.addRow(row);
        }
    }

    public void clearForm() {
        codigoField.setText("");
        estadoCombo.setSelectedIndex(0);
        eficienciaCombo.setSelectedIndex(0);
    }

    public Turbina getTurbinaFromForm() throws Exception {
        String codigo = codigoField.getText().trim();
        if (codigo.isEmpty()) throw new Exception("Código serie es requerido");

        String estado = (String) estadoCombo.getSelectedItem();
        String eficiencia = (String) eficienciaCombo.getSelectedItem();

        Turbina turbina = new Turbina();
        turbina.setCodigoSerie(codigo);
        turbina.setEstado(estado);
        turbina.setEficiencia(eficiencia);

        return turbina;
    }

    public void setTurbinaInForm(Turbina turbina) {
        codigoField.setText(turbina.getCodigoSerie());
        estadoCombo.setSelectedItem(turbina.getEstado());
        eficienciaCombo.setSelectedItem(turbina.getEficiencia());
    }

    public int getSelectedTurbinaId() {
        int selectedRow = turbinasTable.getSelectedRow();
        if (selectedRow >= 0) {
            return (Integer) tableModel.getValueAt(selectedRow, 0);
        }
        return -1;
    }

    // Getters for buttons to attach listeners
    public JButton getAddButton() { return addBtn; }
    public JButton getEditButton() { return editBtn; }
    public JButton getDeleteButton() { return deleteBtn; }
    public JButton getRefreshButton() { return refreshBtn; }
}
