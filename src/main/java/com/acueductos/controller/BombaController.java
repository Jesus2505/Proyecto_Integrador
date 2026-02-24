package com.acueductos.controller;

import com.acueductos.model.Bomba;
import com.acueductos.service.HydraulicNetworkService;
import com.acueductos.view.BombaPanel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Logger;
import java.util.logging.Level;

public class BombaController {
    private BombaPanel view;
    private HydraulicNetworkService service;
    private static final Logger logger = Logger.getLogger(BombaController.class.getName());

    public BombaController(BombaPanel view, HydraulicNetworkService service) {
        this.view = view;
        this.service = service;
        initView();
        attachListeners();
    }

    private void initView() {
        try {
            refreshTable();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error initializing bomba view", e);
            JOptionPane.showMessageDialog(view, "Error cargando datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void attachListeners() {
        view.getAddButton().addActionListener(e -> addBomba());
        view.getEditButton().addActionListener(e -> editBomba());
        view.getDeleteButton().addActionListener(e -> deleteBomba());
        view.getRefreshButton().addActionListener(e -> refreshTable());
    }

    private void addBomba() {
        try {
            Bomba bomba = view.getBombaFromForm();
            service.createBomba(bomba);
            view.clearForm();
            refreshTable();
            logger.info("Bomba creada: " + bomba.getCodigoSerie());
            JOptionPane.showMessageDialog(view, "Bomba agregada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error creando bomba", e);
            JOptionPane.showMessageDialog(view, "Error creando bomba: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editBomba() {
        try {
            int selectedId = view.getSelectedBombaId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, "Seleccione una bomba para editar", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Bomba bomba = view.getBombaFromForm();
            bomba.setId(selectedId);
            service.updateBomba(bomba);
            refreshTable();
            logger.info("Bomba actualizada: " + bomba.getCodigoSerie());
            JOptionPane.showMessageDialog(view, "Bomba actualizada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error actualizando bomba", e);
            JOptionPane.showMessageDialog(view, "Error actualizando bomba: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteBomba() {
        try {
            int selectedId = view.getSelectedBombaId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, "Seleccione una bomba para eliminar", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(view, "¿Está seguro de eliminar esta bomba?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                service.deleteBomba(selectedId);
                refreshTable();
                logger.info("Bomba eliminada: ID " + selectedId);
                JOptionPane.showMessageDialog(view, "Bomba eliminada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error eliminando bomba", e);
            JOptionPane.showMessageDialog(view, "Error eliminando bomba: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTable() {
        try {
            view.updateTable(service.getBombas());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error refrescando tabla de bombas", e);
            JOptionPane.showMessageDialog(view, "Error cargando bombas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public BombaPanel getView() {
        return view;
    }

    public int getBombaCount() {
        return service.getBombas().size();
    }
}
