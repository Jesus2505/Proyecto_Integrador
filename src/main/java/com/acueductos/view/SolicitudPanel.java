package com.acueductos.view;

import com.acueductos.datastructures.MyQueue;
import com.acueductos.model.*;
import com.acueductos.service.HydraulicNetworkService;

import javax.swing.*;
import java.awt.*;

public class SolicitudPanel extends JPanel {
    private HydraulicNetworkService service;
    private JTextField txtComponente, txtCodigoSerie;
    private JComboBox<TipoSolicitud> cbTipo;
    private JButton btnCreate, btnProcesarBomba, btnProcesarTurbina;

    public SolicitudPanel(HydraulicNetworkService service) {
        this.service = service;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nueva Solicitud de Mantenimiento"));

        formPanel.add(new JLabel("Tipo:"));
        cbTipo = new JComboBox<>(TipoSolicitud.values());
        formPanel.add(cbTipo);

        formPanel.add(new JLabel("Componente:"));
        txtComponente = new JTextField();
        formPanel.add(txtComponente);

        formPanel.add(new JLabel("Código Serie:"));
        txtCodigoSerie = new JTextField();
        formPanel.add(txtCodigoSerie);

        btnCreate = new JButton("Crear Solicitud");
        btnCreate.addActionListener(e -> createSolicitud());
        formPanel.add(btnCreate);

        btnProcesarBomba = new JButton("Procesar Bomba");
        btnProcesarBomba.addActionListener(e -> procesarBomba());
        formPanel.add(btnProcesarBomba);

        btnProcesarTurbina = new JButton("Procesar Turbina");
        btnProcesarTurbina.addActionListener(e -> procesarTurbina());
        formPanel.add(btnProcesarTurbina);

        add(formPanel, BorderLayout.NORTH);

        // Display queues
        JPanel queuePanel = new JPanel(new GridLayout(1, 2));
        queuePanel.add(createQueuePanel("Cola Bombas", service.getColaBombas()));
        queuePanel.add(createQueuePanel("Cola Turbinas", service.getColaTurbinas()));
        add(queuePanel, BorderLayout.CENTER);
    }

    private void createSolicitud() {
        try {
            TipoSolicitud tipo = (TipoSolicitud) cbTipo.getSelectedItem();
            String componente = txtComponente.getText();
            String codigoSerie = txtCodigoSerie.getText();

            SolicitudMantenimiento solicitud = new SolicitudMantenimiento(tipo, componente, codigoSerie);
            service.agregarSolicitud(solicitud);
            clearForm();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void procesarBomba() {
        SolicitudMantenimiento s = service.procesarSolicitudBomba();
        if (s != null) {
            JOptionPane.showMessageDialog(this, "Procesada solicitud para bomba: " + s.getCodigoSerie());
        } else {
            JOptionPane.showMessageDialog(this, "No hay solicitudes pendientes para bombas");
        }
    }

    private void procesarTurbina() {
        SolicitudMantenimiento s = service.procesarSolicitudTurbina();
        if (s != null) {
            JOptionPane.showMessageDialog(this, "Procesada solicitud para turbina: " + s.getCodigoSerie());
        } else {
            JOptionPane.showMessageDialog(this, "No hay solicitudes pendientes para turbinas");
        }
    }

    private JPanel createQueuePanel(String title, MyQueue<SolicitudMantenimiento> queue) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        // Display queue contents
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < queue.size(); i++) {
            // Note: MyQueue doesn't have get(i), so this is simplified
            sb.append("Solicitud ").append(i + 1).append("\n");
        }
        textArea.setText(sb.toString());
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        return panel;
    }

    public void clearForm() {
        txtComponente.setText("");
        txtCodigoSerie.setText("");
    }

    public JButton getAddButton() { return btnCreate; }
    public JButton getProcessBombaButton() { return btnProcesarBomba; }
    public JButton getProcessTurbinaButton() { return btnProcesarTurbina; }
    public JButton getRefreshButton() { return new JButton("Refresh"); } // Add a refresh button

    public SolicitudMantenimiento getSolicitudFromForm() throws Exception {
        TipoSolicitud tipo = (TipoSolicitud) cbTipo.getSelectedItem();
        String componente = txtComponente.getText().trim();
        String codigoSerie = txtCodigoSerie.getText().trim();

        if (componente.isEmpty() || codigoSerie.isEmpty()) {
            throw new Exception("Todos los campos son requeridos");
        }

        return new SolicitudMantenimiento(tipo, componente, codigoSerie);
    }

    public void updateQueues(MyQueue<SolicitudMantenimiento> colaBombas, MyQueue<SolicitudMantenimiento> colaTurbinas) {
        // Refresh the queue panels
        removeAll();
        initComponents();
        revalidate();
        repaint();
    }
}
