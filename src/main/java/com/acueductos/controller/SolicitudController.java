package com.acueductos.controller;

import com.acueductos.model.SolicitudMantenimiento;
import com.acueductos.service.HydraulicNetworkService;
import com.acueductos.view.SolicitudPanel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Logger;
import java.util.logging.Level;

public class SolicitudController {
    private SolicitudPanel view;
    private HydraulicNetworkService service;
    private static final Logger logger = Logger.getLogger(SolicitudController.class.getName());

    public SolicitudController(SolicitudPanel view, HydraulicNetworkService service) {
        this.view = view;
        this.service = service;
        initView();
        attachListeners();
    }

    private void initView() {
        try {
            refreshQueues();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error initializing solicitud view", e);
            JOptionPane.showMessageDialog(view, "Error cargando datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void attachListeners() {
        view.getAddButton().addActionListener(e -> addSolicitud());
        view.getProcessBombaButton().addActionListener(e -> processBomba());
        view.getProcessTurbinaButton().addActionListener(e -> processTurbina());
        view.getRefreshButton().addActionListener(e -> refreshQueues());
    }

    private void addSolicitud() {
        try {
            SolicitudMantenimiento solicitud = view.getSolicitudFromForm();
            service.agregarSolicitud(solicitud);
            view.clearForm();
            refreshQueues();
            logger.info("Solicitud agregada: " + solicitud.getComponente());
            JOptionPane.showMessageDialog(view, "Solicitud agregada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error creando solicitud", e);
            JOptionPane.showMessageDialog(view, "Error creando solicitud: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void processBomba() {
        try {
            SolicitudMantenimiento processed = service.procesarSolicitudBomba();
            if (processed != null) {
                refreshQueues();
                logger.info("Solicitud de bomba procesada: " + processed.getComponente());
                JOptionPane.showMessageDialog(view, "Solicitud de bomba procesada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(view, "No hay solicitudes de bomba pendientes", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error procesando solicitud de bomba", e);
            JOptionPane.showMessageDialog(view, "Error procesando solicitud: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void processTurbina() {
        try {
            SolicitudMantenimiento processed = service.procesarSolicitudTurbina();
            if (processed != null) {
                refreshQueues();
                logger.info("Solicitud de turbina procesada: " + processed.getDescripcion());
                JOptionPane.showMessageDialog(view, "Solicitud de turbina procesada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(view, "No hay solicitudes de turbina pendientes", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error procesando solicitud de turbina", e);
            JOptionPane.showMessageDialog(view, "Error procesando solicitud: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshQueues() {
        try {
            view.updateQueues(service.getColaBombas(), service.getColaTurbinas());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error refrescando colas", e);
            JOptionPane.showMessageDialog(view, "Error cargando solicitudes: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public SolicitudPanel getView() {
        return view;
    }

    public int getPendingSolicitudesCount() {
        return service.getColaBombas().size() + service.getColaTurbinas().size();
    }
}
