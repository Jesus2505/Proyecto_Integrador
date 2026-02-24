package com.acueductos.controller;

import com.acueductos.model.Turbina;
import com.acueductos.service.HydraulicNetworkService;
import com.acueductos.view.TurbinaPanel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Logger;
import java.util.logging.Level;

public class TurbinaController {
    private TurbinaPanel view;
    private HydraulicNetworkService service;
    private static final Logger logger = Logger.getLogger(TurbinaController.class.getName());

    public TurbinaController(TurbinaPanel view, HydraulicNetworkService service) {
        this.view = view;
        this.service = service;
        initView();
        attachListeners();
    }

    private void initView() {
        try {
            refreshTable();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error initializing turbina view", e);
            JOptionPane.showMessageDialog(view, "Error cargando datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void attachListeners() {
        view.getAddButton().addActionListener(e -> addTurbina());
        view.getEditButton().addActionListener(e -> editTurbina());
        view.getDeleteButton().addActionListener(e -> deleteTurbina());
        view.getRefreshButton().addActionListener(e -> refreshTable());
    }

    private void addTurbina() {
        try {
            Turbina turbina = view.getTurbinaFromForm();
            service.createTurbina(turbina);
            view.clearForm();
            refreshTable();
            logger.info("Turbina creada: " + turbina.getCodigoSerie());
            JOptionPane.showMessageDialog(view, "Turbina agregada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error creando turbina", e);
            JOptionPane.showMessageDialog(view, "Error creando turbina: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editTurbina() {
        try {
            int selectedId = view.getSelectedTurbinaId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, "Seleccione una turbina para editar", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Turbina turbina = view.getTurbinaFromForm();
            turbina.setId(selectedId);
            service.updateTurbina(turbina);
            refreshTable();
            logger.info("Turbina actualizada: " + turbina.getCodigoSerie());
            JOptionPane.showMessageDialog(view, "Turbina actualizada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error actualizando turbina", e);
            JOptionPane.showMessageDialog(view, "Error actualizando turbina: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteTurbina() {
        try {
            int selectedId = view.getSelectedTurbinaId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, "Seleccione una turbina para eliminar", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(view, "¿Está seguro de eliminar esta turbina?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                service.deleteTurbina(selectedId);
                refreshTable();
                logger.info("Turbina eliminada: ID " + selectedId);
                JOptionPane.showMessageDialog(view, "Turbina eliminada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error eliminando turbina", e);
            JOptionPane.showMessageDialog(view, "Error eliminando turbina: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTable() {
        try {
            view.updateTable(service.getTurbinas());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error refrescando tabla de turbinas", e);
            JOptionPane.showMessageDialog(view, "Error cargando turbinas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public TurbinaPanel getView() {
        return view;
    }

    public int getTurbinaCount() {
        return service.getTurbinas().size();
    }
}
