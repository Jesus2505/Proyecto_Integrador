package com.acueductos;

import com.acueductos.service.HydraulicNetworkService;
import com.acueductos.view.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
