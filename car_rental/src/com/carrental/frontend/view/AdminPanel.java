package com.carrental.frontend.view;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import com.carrental.frontend.model.Car;
import com.carrental.frontend.service.ApiService;

public class AdminPanel extends JPanel {
    private final ApiService apiService;
    private final Runnable refreshCallback;
    private final JComboBox<Car> carBox = new JComboBox<>();
    private final JTextField priceField = new JTextField();

    public AdminPanel(ApiService apiService, Runnable refreshCallback) {
        this.apiService = apiService;
        this.refreshCallback = refreshCallback;
        setLayout(new GridLayout(3, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(50, 60, 50, 60));

        add(new JLabel("차량 선택")); add(carBox);
        add(new JLabel("변경할 하루 대여료")); add(priceField);
        add(new JLabel());
        JButton updateButton = new JButton("대여료 변경");
        add(updateButton);
        updateButton.addActionListener(e -> updatePrice());
        refreshView();
    }

    public void refreshView() {
        carBox.removeAllItems();
        for (Car car : apiService.getCars()) carBox.addItem(car);
    }

    private void updatePrice() {
        Car car = (Car) carBox.getSelectedItem();
        if (car == null) {
            JOptionPane.showMessageDialog(this, "차량을 선택해 주세요.");
            return;
        }
        try {
            int price = Integer.parseInt(priceField.getText().trim());
            apiService.updateDailyPrice(car.getId(), price);
            JOptionPane.showMessageDialog(this, "대여료가 변경되었습니다.");
            priceField.setText("");
            refreshCallback.run();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "대여료를 확인해 주세요: " + ex.getMessage());
        }
    }
}
