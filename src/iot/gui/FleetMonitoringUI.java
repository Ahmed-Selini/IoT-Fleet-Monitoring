package iot.gui;

import iot.csv.VehicleCsvLoader;
import iot.model.VehicleData;
import iot.service.VehicleService;
import iot.comparator.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FleetMonitoringUI extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextArea outputArea;

    private List<VehicleData> vehicles = new ArrayList<>();
    private VehicleService service = new VehicleService();

    public FleetMonitoringUI() {
        setTitle("IoT Fleet Monitoring");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // ===== Table =====
        tableModel = new DefaultTableModel(
                new String[]{"Vehicle ID", "Time", "Speed", "Fuel", "Temperature"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== Buttons =====
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));

        JButton loadBtn = new JButton("Load Data");
        JButton sortSpeedBtn = new JButton("Sort by Speed");
        JButton sortFuelBtn = new JButton("Sort by Fuel");
        JButton fastBtn = new JButton("Fast Vehicles");
        JButton lowFuelBtn = new JButton("Low Fuel Vehicles");
        JButton avgBtn = new JButton("Average Speed");

        buttonPanel.add(loadBtn);
        buttonPanel.add(sortSpeedBtn);
        buttonPanel.add(sortFuelBtn);
        buttonPanel.add(fastBtn);
        buttonPanel.add(lowFuelBtn);
        buttonPanel.add(avgBtn);

        add(buttonPanel, BorderLayout.NORTH);

        // ===== Output Area =====
        outputArea = new JTextArea(6, 20);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        // ===== Actions =====
        loadBtn.addActionListener(e -> loadData());
        sortSpeedBtn.addActionListener(e -> sortBySpeed());
        sortFuelBtn.addActionListener(e -> sortByFuel());
        fastBtn.addActionListener(e -> showFast());
        lowFuelBtn.addActionListener(e -> showLowFuel());
        avgBtn.addActionListener(e -> showAverage());
    }

    private void loadData() {
        try {
            vehicles = VehicleCsvLoader.loadFromFile("vehicles.csv");
            refreshTable(vehicles);
            outputArea.setText("Data loaded successfully.\nTotal vehicles: " + vehicles.size());
        } catch (Exception e) {
            outputArea.setText("Error loading CSV file.");
        }
    }

    private void sortBySpeed() {
        vehicles.sort(new VehicleSpeedComparator());
        refreshTable(vehicles);
        outputArea.setText("Sorted by speed.");
    }

    private void sortByFuel() {
        vehicles.sort(new VehicleFuelComparator());
        refreshTable(vehicles);
        outputArea.setText("Sorted by fuel level.");
    }

    private void showFast() {
        List<VehicleData> fast = service.filterFast(vehicles, 90);
        refreshTable(fast);
        outputArea.setText("Fast vehicles (speed > 90). Count: " + fast.size());
    }

    private void showLowFuel() {
        List<VehicleData> lowFuelVehicles = vehicles.stream()
                .filter(v -> v.getFuelLevel() < 30)
                .toList();

        refreshTable(lowFuelVehicles);

        outputArea.setText(
                "Low fuel vehicles (fuel < 30%). Count: "
                        + lowFuelVehicles.size()
        );
    }


    private void showAverage() {
        double avg = service.averageSpeed(vehicles);

        refreshTable(vehicles);

        outputArea.setText(
                "Average speed of the whole fleet = "
                        + String.format("%.2f", avg)
                        + " km/h"
        );
    }


    private void refreshTable(List<VehicleData> list) {
        tableModel.setRowCount(0);
        for (VehicleData v : list) {
            tableModel.addRow(new Object[]{
                    v.getVehicleId(),
                    v.getTimestamp(),
                    v.getSpeed(),
                    v.getFuelLevel(),
                    v.getTemperature()
            });
        }
    }
}
