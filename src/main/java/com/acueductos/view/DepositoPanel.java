package com.acueductos.view;

import com.acueductos.model.Deposito;
import com.acueductos.model.Tanque;
import com.acueductos.model.CisternasS;
import com.acueductos.model.CisternasC;
import com.acueductos.model.Estado;
import com.acueductos.model.TipoAbasto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DepositoPanel extends JPanel {
    private JTable depositosTable;
    private DefaultTableModel tableModel;
    private JButton addBtn;
    private JButton editBtn;
    private JButton deleteBtn;
    private JButton refreshBtn;

    private JTextField codigoField;
    private JTextField capacidadField;
    private JComboBox<String> estadoCombo;
    private JComboBox<String> tipoAbastoCombo;
    private JComboBox<String> tipoDepositoCombo;
    private JTextField formaField;
    private JTextField compartimentosField;

    public DepositoPanel() {
        initializeComponents();
        setupLayout();
        setupListeners();
    }

    private void initializeComponents() {
        String[] columnNames = {"ID", "Código Serie", "Capacidad", "Estado", "Tipo Abasto", "Tipo Depósito", "Forma", "Compartimentos"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        depositosTable = new JTable(tableModel);
        depositosTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        addBtn = new JButton("Agregar");
        editBtn = new JButton("Editar");
        deleteBtn = new JButton("Eliminar");
        refreshBtn = new JButton("Actualizar");

        codigoField = new JTextField(20);
        capacidadField = new JTextField(20);
        // IMPORTANTE: Valores en MAYÚSCULAS para que coincidan con los Enums
        estadoCombo = new JComboBox<>(new String[]{"OPERATIVO", "MANTENIMIENTO", "FUERA_DE_SERVICIO"});
        tipoAbastoCombo = new JComboBox<>(new String[]{"POTABLE", "INDUSTRIAL", "RESIDUAL"});
        tipoDepositoCombo = new JComboBox<>(new String[]{"tanque", "cisternas_s", "cisternas_c"});
        formaField = new JTextField(20);
        compartimentosField = new JTextField(20);
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Lista de Depósitos"));
        tablePanel.add(new JScrollPane(depositosTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);
        tablePanel.add(buttonPanel, BorderLayout.SOUTH);

        add(tablePanel, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Detalles del Depósito"));
        formPanel.setPreferredSize(new Dimension(400, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(new JLabel("Código Serie:"), gbc);
        gbc.gridx = 1; formPanel.add(codigoField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Capacidad:"), gbc);
        gbc.gridx = 1; formPanel.add(capacidadField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 1; formPanel.add(estadoCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(new JLabel("Tipo Abasto:"), gbc);
        gbc.gridx = 1; formPanel.add(tipoAbastoCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 4; formPanel.add(new JLabel("Tipo Depósito:"), gbc);
        gbc.gridx = 1; formPanel.add(tipoDepositoCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 5; formPanel.add(new JLabel("Forma:"), gbc);
        gbc.gridx = 1; formPanel.add(formaField, gbc);

        gbc.gridx = 0; gbc.gridy = 6; formPanel.add(new JLabel("Compartimentos:"), gbc);
        gbc.gridx = 1; formPanel.add(compartimentosField, gbc);

        add(formPanel, BorderLayout.EAST);
    }

    private void setupListeners() {
        tipoDepositoCombo.addActionListener(e -> {
            String tipo = (String) tipoDepositoCombo.getSelectedItem();
            formaField.setEnabled("cisternas_s".equals(tipo) || "cisternas_c".equals(tipo));
            compartimentosField.setEnabled("cisternas_c".equals(tipo));
        });
    }

    // --- MÉTODOS PARA EL CONTROLADOR ---

    public JButton getAddButton() { return addBtn; }
    public JButton getEditButton() { return editBtn; }
    public JButton getDeleteButton() { return deleteBtn; }
    public JButton getRefreshButton() { return refreshBtn; }
    public JTable getDepositosTable() { return depositosTable; }

    public int getSelectedDepositoId() {
        int row = depositosTable.getSelectedRow();
        if (row != -1) {
            return (int) tableModel.getValueAt(row, 0);
        }
        return -1;
    }

    public void updateTable(List<Deposito> depositos) {
        tableModel.setRowCount(0);
        if (depositos == null) return;

        for (Deposito deposito : depositos) {
            if (deposito == null) continue; // Parche para evitar NullPointerException

            Object[] row = {
                    deposito.getId(),
                    deposito.getCodigoSerie(),
                    deposito.getCapacidad(),
                    deposito.getEstado(),
                    deposito.getTipoAbasto(),
                    deposito.getTipoDeposito(),
                    deposito instanceof CisternasS || deposito instanceof CisternasC ? deposito.getForma() : "",
                    deposito instanceof CisternasC ? ((CisternasC) deposito).getCompartimentos() : 1
            };
            tableModel.addRow(row);
        }
    }

    public void clearForm() {
        codigoField.setText("");
        capacidadField.setText("");
        estadoCombo.setSelectedIndex(0);
        tipoAbastoCombo.setSelectedIndex(0);
        tipoDepositoCombo.setSelectedIndex(0);
        formaField.setText("");
        compartimentosField.setText("");
    }

    public Deposito getDepositoFromForm() throws Exception {
        String codigo = codigoField.getText().trim();
        if (codigo.isEmpty()) throw new Exception("Código serie es requerido");

        double capacidad;
        try {
            capacidad = Double.parseDouble(capacidadField.getText().trim());
        } catch (NumberFormatException e) {
            throw new Exception("Capacidad debe ser un número válido");
        }

        String estadoStr = (String) estadoCombo.getSelectedItem();
        String abastoStr = (String) tipoAbastoCombo.getSelectedItem();
        String tipoDeposito = (String) tipoDepositoCombo.getSelectedItem();

        Estado estado = Estado.valueOf(estadoStr);
        TipoAbasto tipoAbasto = TipoAbasto.valueOf(abastoStr);

        switch (tipoDeposito) {
            case "tanque":
                return new Tanque(codigo, capacidad, estado, tipoAbasto, "");
            case "cisternas_s":
                String formaS = formaField.getText().trim();
                if (formaS.isEmpty()) throw new Exception("Forma es requerida");
                return new CisternasS(codigo, capacidad, estado, tipoAbasto, formaS);
            case "cisternas_c":
                String formaC = formaField.getText().trim();
                int comp = Integer.parseInt(compartimentosField.getText().trim());
                return new CisternasC(codigo, capacidad, estado, tipoAbasto, formaC, comp);
            default:
                throw new Exception("Tipo inválido");
        }
    }

    public void setDepositoInForm(Deposito deposito) {
        if (deposito == null) return;
        codigoField.setText(deposito.getCodigoSerie());
        capacidadField.setText(String.valueOf(deposito.getCapacidad()));
        estadoCombo.setSelectedItem(deposito.getEstado().toString());
        tipoAbastoCombo.setSelectedItem(deposito.getTipoAbasto().toString());
    }
}