package com.acueductos.controller;

import com.acueductos.model.Deposito;
import com.acueductos.service.HydraulicNetworkService;
import com.acueductos.view.DepositoPanel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

public class DepositoController {
    private DepositoPanel view;
    private HydraulicNetworkService service;
    private static final Logger logger = Logger.getLogger(DepositoController.class.getName());

    public DepositoController(DepositoPanel view, HydraulicNetworkService service) {
        this.view = view;
        this.service = service;
        initView();
        attachListeners();
    }

    private void initView() {
        try {
            refreshTable();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error initializing deposito view", e);
            JOptionPane.showMessageDialog(view, "Error cargando datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void attachListeners() {
        view.getAddButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addDeposito();
            }
        });

        view.getEditButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editDeposito();
            }
        });

        view.getDeleteButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteDeposito();
            }
        });

        view.getRefreshButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshTable();
            }
        });
    }

    private void addDeposito() {
        try {
            Deposito deposito = view.getDepositoFromForm();
            service.createDeposito(deposito);
            view.clearForm();
            refreshTable();
            logger.info("Depósito creado: " + deposito.getCodigoSerie());
            JOptionPane.showMessageDialog(view, "Depósito agregado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error creando depósito", e);
            JOptionPane.showMessageDialog(view, "Error creando depósito: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editDeposito() {
        try {
            int selectedId = view.getSelectedDepositoId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, "Seleccione un depósito para editar", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Deposito deposito = view.getDepositoFromForm();
            deposito.setId(selectedId);
            service.updateDeposito(deposito);
            refreshTable();
            logger.info("Depósito actualizado: " + deposito.getCodigoSerie());
            JOptionPane.showMessageDialog(view, "Depósito actualizado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error actualizando depósito", e);
            JOptionPane.showMessageDialog(view, "Error actualizando depósito: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteDeposito() {
        try {
            int selectedId = view.getSelectedDepositoId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, "Seleccione un depósito para eliminar", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(view, "¿Está seguro de eliminar este depósito?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                service.deleteDeposito(selectedId);
                refreshTable();
                logger.info("Depósito eliminado: ID " + selectedId);
                JOptionPane.showMessageDialog(view, "Depósito eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error eliminando depósito", e);
            JOptionPane.showMessageDialog(view, "Error eliminando depósito: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    private void refreshTable() {
        try {
            view.updateTable((List<Deposito>) service.getDepositos());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error refrescando tabla de depósitos", e);
            JOptionPane.showMessageDialog(view, "Error cargando depósitos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public DepositoPanel getView() {
        return view;
    }

    public int getDepositoCount() {
        return service.getDepositos().size();
    }
}
