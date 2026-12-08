package com.carrental.frontend.view;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import com.carrental.frontend.service.ApiService;

public class HomePanel extends JPanel {
    private final ApiService apiService;
    private final JLabel availableLabel = new JLabel("", JLabel.CENTER);
    private final JLabel activeLabel = new JLabel("", JLabel.CENTER);

    public HomePanel(ApiService apiService) {
        this.apiService = apiService;
        setLayout(new GridLayout(2, 1, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        add(availableLabel);
        add(activeLabel);
        refreshView();
    }

    public void refreshView() {
        availableLabel.setText("대여 가능한 차량: " + apiService.getAvailableCarCount() + "대");
        activeLabel.setText("현재 대여 중인 예약: " + apiService.getActiveRentalCount() + "건");
    }
}
