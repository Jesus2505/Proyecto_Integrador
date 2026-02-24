package com.acueductos.view;

import com.acueductos.model.Bomba;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class BombaPanel extends JPanel {
    private JTable bombasTable;
    private DefaultTableModel tableModel;
    private JButton addBtn;
    private JButton editBtn;
    private JButton deleteBtn;
    private JButton refreshBtn;

    private JTextField codigoField;
    private JTextField potenciaField;
    private JComboBox<String> estadoCombo;
    private JComboBox<String> tipoFuncionamientoCombo;

    public BombaPanel() {
        initializeComponents();
        setupLayout();
        setupListeners();
    }

    private void initializeComponents() {
        // Table
        String[] columnNames = {"ID", "Código Serie", "Estado", "Tipo Funcionamiento", "Potencia HP"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bombasTable = new JTable(tableModel);
        bombasTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Buttons
        addBtn = new JButton("Agregar");
        editBtn = new JButton("Editar");
        deleteBtn = new JButton("Eliminar");
        refreshBtn = new JButton("Actualizar");

        // Form fields
        codigoField = new JTextField(20);
        potenciaField = new JTextField(20);
        estadoCombo = new JComboBox<>(new String[]{"operativo", "mantenimiento", "fuera_de_servicio"});
        tipoFuncionamientoCombo = new JComboBox<>(new String[]{"centrifuga", "axial", "sumergible"});
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Lista de Bombas"));
        tablePanel.add(new JScrollPane(bombasTable), BorderLayout.CENTER);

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
        formPanel.setBorder(BorderFactory.createTitledBorder("Detalles de la Bomba"));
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
        formPanel.add(new JLabel("Tipo Funcionamiento:"), gbc);
        gbc.gridx = 1;
        formPanel.add(tipoFuncionamientoCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Potencia HP:"), gbc);
        gbc.gridx = 1;
        formPanel.add(potenciaField, gbc);

        add(formPanel, BorderLayout.EAST);
    }

    private void setupListeners() {
        // No listeners here, handled by controller
    }

    public void updateTable(ArrayList<Bomba> bombas) {
        tableModel.setRowCount(0);
        for (int i = 0; i < bombas.size(); i++) {
            Bomba bomba = bombas.get(i);
            Object[] row = {
                bomba.getId(),
                bomba.getCodigoSerie(),
                bomba.getEstado(),
                bomba.getTipoFuncionamiento(),
                bomba.getPotenciaHP()
            };
            tableModel.addRow(row);
        }
    }

    public void clearForm() {
        codigoField.setText("");
        potenciaField.setText("");
        estadoCombo.setSelectedIndex(0);
        tipoFuncionamientoCombo.setSelectedIndex(0);
    }

    public Bomba getBombaFromForm() throws Exception {
        String codigo = codigoField.getText().trim();
        if (codigo.isEmpty()) throw new Exception("Código serie es requerido");

        String estado = (String) estadoCombo.getSelectedItem();
        String tipoFuncionamiento = (String) tipoFuncionamientoCombo.getSelectedItem();

        double potencia;
        try {
            potencia = Double.parseDouble(potenciaField.getText().trim());
        } catch (NumberFormatException e) {
            throw new Exception("Potencia debe ser un número válido");
        }

        Bomba bomba = new Bomba();
        bomba.setCodigoSerie(codigo);
        bomba.setEstado(estado);
        bomba.setTipoFuncionamiento(tipoFuncionamiento);
        bomba.setPotenciaHP(potencia);

        return bomba;
    }

    public void setBombaInForm(Bomba bomba) {
        codigoField.setText(bomba.getCodigoSerie());
        estadoCombo.setSelectedItem(bomba.getEstado());
        tipoFuncionamientoCombo.setSelectedItem(bomba.getTipoFuncionamiento());
        potenciaField.setText(String.valueOf(bomba.getPotenciaHP()));
    }

    public int getSelectedBombaId() {
        int selectedRow = bombasTable.getSelectedRow();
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
