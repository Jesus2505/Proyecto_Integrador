package com.acueductos.view;

import com.acueductos.service.HydraulicNetworkService;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private HydraulicNetworkService service;

    public DashboardPanel(HydraulicNetworkService service) {
        this.service = service;
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridLayout(2, 2, 10, 10));

        // Statistics
        add(createStatPanel("Total Depósitos", String.valueOf(service.getDepositos().size())));
        add(createStatPanel("Total Bombas", String.valueOf(service.getBombas().size())));
        add(createStatPanel("Total Turbinas", String.valueOf(service.getTurbinas().size())));
        add(createStatPanel("Solicitudes Pendientes", String.valueOf(service.getColaBombas().size() + service.getColaTurbinas().size())));
    }

    private JPanel createStatPanel(String title, String value) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));
        JLabel label = new JLabel(value, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }
}
