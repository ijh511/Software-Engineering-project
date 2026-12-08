package com.carrental.frontend.view;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

import com.carrental.frontend.service.ApiService;

public class MainFrame extends JFrame {
    private final ApiService apiService = ApiService.getInstance();

    private final HomePanel homePanel = new HomePanel(apiService);
    private final CarListPanel carListPanel = new CarListPanel(apiService);
    private final ReservationPanel reservationPanel;
    private final RentalHistoryPanel rentalHistoryPanel = new RentalHistoryPanel(apiService);
    private final ReturnPanel returnPanel;
    private final AdminPanel adminPanel;

    public MainFrame() {
        setTitle("렌터카 예약 및 차량 관리 시스템");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        reservationPanel = new ReservationPanel(apiService, this::refreshAll);
        returnPanel = new ReturnPanel(apiService, this::refreshAll);
        adminPanel = new AdminPanel(apiService, this::refreshAll);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("홈", homePanel);
        tabs.addTab("차량 목록", carListPanel);
        tabs.addTab("예약", reservationPanel);
        tabs.addTab("대여 내역", rentalHistoryPanel);
        tabs.addTab("반납", returnPanel);
        tabs.addTab("관리자", adminPanel);

        tabs.addChangeListener(e -> refreshAll());
        add(tabs, BorderLayout.CENTER);
    }

    private void refreshAll() {
        homePanel.refreshView();
        carListPanel.refreshView();
        reservationPanel.refreshView();
        rentalHistoryPanel.refreshView();
        returnPanel.refreshView();
        adminPanel.refreshView();
    }
}
