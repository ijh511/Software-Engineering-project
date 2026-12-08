package com.carrental.frontend.view;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import com.carrental.frontend.model.Car;
import com.carrental.frontend.service.ApiService;

public class CarListPanel extends JPanel {
    private final ApiService apiService;
    private final DefaultTableModel model;

    public CarListPanel(ApiService apiService) {
        this.apiService = apiService;
        setLayout(new BorderLayout());
        model = new DefaultTableModel(
            new Object[]{"차량 번호", "차량명", "종류", "하루 대여료", "대여 가능", "전체 수량"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        refreshView();
    }

    public void refreshView() {
        model.setRowCount(0);
        for (Car car : apiService.getCars()) {
            model.addRow(new Object[]{car.getId(), car.getName(), car.getType(),
                car.getDailyPrice() + "원", car.getAvailableCount() + "대",
                car.getTotalCount() + "대"});
        }
    }
}
