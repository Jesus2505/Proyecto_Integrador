package com.acueductos.service;

import com.acueductos.dao.*;
import com.acueductos.datastructures.MyArrayList;
import com.acueductos.datastructures.MyQueue;
import com.acueductos.datastructures.MyStack;
import com.acueductos.model.*;

import java.util.ArrayList;
import java.util.List;

public class HydraulicNetworkService {
    private DepositoDao depositoDao = new DepositoDaoImpl();
    private BombaDao bombaDao = new BombaDaoImpl();
    private TurbinaDao turbinaDao = new TurbinaDaoImpl();
    private SolicitudDao solicitudDao = new SolicitudDaoImpl();

    // Data structures
    private ArrayList<Deposito> depositos = new ArrayList<>();
    private ArrayList<Bomba> bombas = new ArrayList<>();
    private ArrayList<Turbina> turbinas = new ArrayList<>();

    // Queues for maintenance requests
    private MyQueue<SolicitudMantenimiento> colaBombas = new MyQueue<>();
    private MyQueue<SolicitudMantenimiento> colaTurbinas = new MyQueue<>();

    // Stacks for undo
    private MyStack<Deposito> pilaDepositos = new MyStack<>();
    private MyStack<Bomba> pilaBombas = new MyStack<>();
    private MyStack<Turbina> pilaTurbinas = new MyStack<>();

    public HydraulicNetworkService() {
        try {
            loadData();
        } catch (RuntimeException e) {
            System.err.println("Error loading data from database: " + e.getMessage());
            System.err.println("Continuing with empty data. Please set up the database.");
        }
    }

    private void loadData() {
        try {
            depositos = new ArrayList<>();
            for (Deposito d : depositoDao.findAll()) {
                depositos.add(d);
            }
            bombas = new ArrayList<>();
            for (Bomba b : bombaDao.findAll()) {
                bombas.add(b);
            }
            turbinas = new ArrayList<>();
            for (Turbina t : turbinaDao.findAll()) {
                turbinas.add(t);
            }
            // Load solicitudes and enqueue
            for (SolicitudMantenimiento s : solicitudDao.findAll()) {
                if ("bomba".equals(s.getComponente())) {
                    colaBombas.enqueue(s);
                } else if ("turbina".equals(s.getComponente())) {
                    colaTurbinas.enqueue(s);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading data from database: " + e.getMessage());
            System.err.println("Continuing with empty data. Please set up the database.");
        }
    }

    // CRUD Depositos
    public void createDeposito(Deposito deposito) {
        depositoDao.create(deposito);
        depositos.add(deposito);
    }

    public Deposito readDeposito(int id) {
        return depositoDao.read(id);
    }

    public void updateDeposito(Deposito deposito) {
        Deposito old = readDeposito(deposito.getId());
        pilaDepositos.push(old); // for undo
        depositoDao.update(deposito);
        // update in list
        for (int i = 0; i < depositos.size(); i++) {
            if (depositos.get(i).getId() == deposito.getId()) {
                depositos.remove(i);
                depositos.add(deposito);
                break;
            }
        }
    }

    public void deleteDeposito(int id) {
        Deposito old = readDeposito(id);
        pilaDepositos.push(old); // for undo
        depositoDao.delete(id);
        for (int i = 0; i < depositos.size(); i++) {
            if (depositos.get(i).getId() == id) {
                depositos.remove(i);
                break;
            }
        }
    }

    public ArrayList<Deposito> getDepositos() {
        return depositos;
    }

    // Similar for Bomba and Turbina
    public void createBomba(Bomba bomba) {
        bombaDao.create(bomba);
        bombas.add(bomba);
    }

    public Bomba readBomba(int id) {
        return bombaDao.read(id);
    }

    public void updateBomba(Bomba bomba) {
        Bomba old = readBomba(bomba.getId());
        pilaBombas.push(old);
        bombaDao.update(bomba);
        for (int i = 0; i < bombas.size(); i++) {
            if (bombas.get(i).getId() == bomba.getId()) {
                bombas.remove(i);
                bombas.add(bomba);
                break;
            }
        }
    }

    public void deleteBomba(int id) {
        Bomba old = readBomba(id);
        pilaBombas.push(old);
        bombaDao.delete(id);
        for (int i = 0; i < bombas.size(); i++) {
            if (bombas.get(i).getId() == id) {
                bombas.remove(i);
                break;
            }
        }
    }

    public ArrayList<Bomba> getBombas() {
        return bombas;
    }

    public void createTurbina(Turbina turbina) {
        turbinaDao.create(turbina);
        turbinas.add(turbina);
    }

    public Turbina readTurbina(int id) {
        return turbinaDao.read(id);
    }

    public void updateTurbina(Turbina turbina) {
        Turbina old = readTurbina(turbina.getId());
        pilaTurbinas.push(old);
        turbinaDao.update(turbina);
        for (int i = 0; i < turbinas.size(); i++) {
            if (turbinas.get(i).getId() == turbina.getId()) {
                turbinas.remove(i);
                turbinas.add(turbina);
                break;
            }
        }
    }

    public void deleteTurbina(int id) {
        Turbina old = readTurbina(id);
        pilaTurbinas.push(old);
        turbinaDao.delete(id);
        for (int i = 0; i < turbinas.size(); i++) {
            if (turbinas.get(i).getId() == id) {
                turbinas.remove(i);
                break;
            }
        }
    }

    public ArrayList<Turbina> getTurbinas() {
        return turbinas;
    }

    // Solicitudes
    public void agregarSolicitud(SolicitudMantenimiento solicitud) {
        solicitudDao.create(solicitud);
        if ("bomba".equals(solicitud.getComponente())) {
            colaBombas.enqueue(solicitud);
        } else if ("turbina".equals(solicitud.getComponente())) {
            colaTurbinas.enqueue(solicitud);
        }
    }

    public SolicitudMantenimiento procesarSolicitudBomba() {
        if (!colaBombas.isEmpty()) {
            SolicitudMantenimiento s = colaBombas.dequeue();
            solicitudDao.delete(s.getId());
            return s;
        }
        return null;
    }

    public SolicitudMantenimiento procesarSolicitudTurbina() {
        if (!colaTurbinas.isEmpty()) {
            SolicitudMantenimiento s = colaTurbinas.dequeue();
            solicitudDao.delete(s.getId());
            return s;
        }
        return null;
    }

    public MyQueue<SolicitudMantenimiento> getColaBombas() {
        return colaBombas;
    }

    public MyQueue<SolicitudMantenimiento> getColaTurbinas() {
        return colaTurbinas;
    }

    // Undo
    public void undoDeposito() {
        if (!pilaDepositos.isEmpty()) {
            Deposito old = pilaDepositos.pop();
            if (readDeposito(old.getId()) != null) {
                updateDeposito(old);
            } else {
                createDeposito(old);
            }
        }
    }

    public void undoBomba() {
        if (!pilaBombas.isEmpty()) {
            Bomba old = pilaBombas.pop();
            if (readBomba(old.getId()) != null) {
                updateBomba(old);
            } else {
                createBomba(old);
            }
        }
    }

    public void undoTurbina() {
        if (!pilaTurbinas.isEmpty()) {
            Turbina old = pilaTurbinas.pop();
            if (readTurbina(old.getId()) != null) {
                updateTurbina(old);
            } else {
                createTurbina(old);
            }
        }
    }
}
