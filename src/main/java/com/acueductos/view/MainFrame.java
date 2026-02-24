package com.acueductos.view;

import com.acueductos.controller.DepositoController;
import com.acueductos.controller.BombaController;
import com.acueductos.controller.TurbinaController;
import com.acueductos.controller.SolicitudController;
import com.acueductos.service.HydraulicNetworkService;
import com.acueductos.view.DepositoPanel;
import com.acueductos.view.BombaPanel;
import com.acueductos.view.TurbinaPanel;
import com.acueductos.view.SolicitudPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main application window for the Hydraulic Network Management System.
 * Provides a sidebar navigation interface with dynamic content panels for
 * managing deposits, pumps, turbines, and maintenance requests.
 *
 * @author Hydraulic Network Management System Team
 * @version 1.0
 * @since 2024
 */
public class MainFrame extends JFrame {
    private JPanel mainPanel;
    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private JButton depositosBtn;
    private JButton bombasBtn;
    private JButton turbinasBtn;
    private JButton solicitudesBtn;
    private JButton dashboardBtn;

    private HydraulicNetworkService service;
    private DepositoController depositoController;
    private BombaController bombaController;
    private TurbinaController turbinaController;
    private SolicitudController solicitudController;

    public MainFrame() {
        this.service = new HydraulicNetworkService();
        initializeComponents();
        setupLayout();
        setupControllers();
        setupListeners();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Sistema Gestor de Red Hidráulica - Minas de Matahambre");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initializeComponents() {
        mainPanel = new JPanel(new BorderLayout());
        sidebarPanel = new JPanel();
        contentPanel = new JPanel(new CardLayout());

        depositosBtn = new JButton("Depósitos");
        bombasBtn = new JButton("Bombas");
        turbinasBtn = new JButton("Turbinas");
        solicitudesBtn = new JButton("Solicitudes");
        dashboardBtn = new JButton("Dashboard");

        // Style buttons
        Font buttonFont = new Font("Arial", Font.BOLD, 14);
        depositosBtn.setFont(buttonFont);
        bombasBtn.setFont(buttonFont);
        turbinasBtn.setFont(buttonFont);
        solicitudesBtn.setFont(buttonFont);
        dashboardBtn.setFont(buttonFont);
    }

    private void setupLayout() {
        setContentPane(mainPanel);

        // Sidebar
        sidebarPanel.setLayout(new GridLayout(5, 1, 5, 5));
        sidebarPanel.setBorder(BorderFactory.createTitledBorder("Menú Principal"));
        sidebarPanel.setPreferredSize(new Dimension(200, 0));
        sidebarPanel.add(depositosBtn);
        sidebarPanel.add(bombasBtn);
        sidebarPanel.add(turbinasBtn);
        sidebarPanel.add(solicitudesBtn);
        sidebarPanel.add(dashboardBtn);

        mainPanel.add(sidebarPanel, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
    }

    private void setupControllers() {
        DepositoPanel depositoPanel = new DepositoPanel();
        BombaPanel bombaPanel = new BombaPanel();
        TurbinaPanel turbinaPanel = new TurbinaPanel();
        SolicitudPanel solicitudPanel = new SolicitudPanel(service);

        depositoController = new DepositoController(depositoPanel, service);
        bombaController = new BombaController(bombaPanel, service);
        turbinaController = new TurbinaController(turbinaPanel, service);
        solicitudController = new SolicitudController(solicitudPanel, service);

        contentPanel.add(depositoPanel, "DEPOSITOS");
        contentPanel.add(bombaPanel, "BOMBAS");
        contentPanel.add(turbinaPanel, "TURBINAS");
        contentPanel.add(solicitudPanel, "SOLICITUDES");
        contentPanel.add(createDashboardPanel(), "DASHBOARD");
    }

    private void setupListeners() {
        depositosBtn.addActionListener(e -> showPanel("DEPOSITOS"));
        bombasBtn.addActionListener(e -> showPanel("BOMBAS"));
        turbinasBtn.addActionListener(e -> showPanel("TURBINAS"));
        solicitudesBtn.addActionListener(e -> showPanel("SOLICITUDES"));
        dashboardBtn.addActionListener(e -> showPanel("DASHBOARD"));
    }

    private void showPanel(String panelName) {
        CardLayout cl = (CardLayout) contentPanel.getLayout();
        cl.show(contentPanel, panelName);
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Dashboard - Estadísticas del Sistema"));

        JTextArea statsArea = new JTextArea();
        statsArea.setEditable(false);
        statsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        // Load statistics
        StringBuilder stats = new StringBuilder();
        stats.append("=== ESTADÍSTICAS DEL SISTEMA ===\n\n");

        try {
            stats.append("Depósitos: ").append(depositoController.getDepositoCount()).append("\n");
            stats.append("Bombas: ").append(bombaController.getBombaCount()).append("\n");
            stats.append("Turbinas: ").append(turbinaController.getTurbinaCount()).append("\n");
            stats.append("Solicitudes Pendientes: ").append(solicitudController.getPendingSolicitudesCount()).append("\n");
        } catch (Exception e) {
            stats.append("Error cargando estadísticas: ").append(e.getMessage()).append("\n");
        }

        statsArea.setText(stats.toString());
        panel.add(new JScrollPane(statsArea), BorderLayout.CENTER);

        JButton refreshBtn = new JButton("Actualizar Estadísticas");
        refreshBtn.addActionListener(e -> {
            // Refresh stats
            StringBuilder newStats = new StringBuilder();
            newStats.append("=== ESTADÍSTICAS DEL SISTEMA ===\n\n");
            try {
                newStats.append("Depósitos: ").append(depositoController.getDepositoCount()).append("\n");
                newStats.append("Bombas: ").append(bombaController.getBombaCount()).append("\n");
                newStats.append("Turbinas: ").append(turbinaController.getTurbinaCount()).append("\n");
                newStats.append("Solicitudes Pendientes: ").append(solicitudController.getPendingSolicitudesCount()).append("\n");
            } catch (Exception ex) {
                newStats.append("Error cargando estadísticas: ").append(ex.getMessage()).append("\n");
            }
            statsArea.setText(newStats.toString());
        });

        panel.add(refreshBtn, BorderLayout.SOUTH);

        return panel;
    }
}
