package com.carrental.frontend.view;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import com.carrental.frontend.model.Rental;
import com.carrental.frontend.service.ApiService;

public class RentalHistoryPanel extends JPanel {
    private final ApiService apiService;
    private final DefaultTableModel model;

    public RentalHistoryPanel(ApiService apiService) {
        this.apiService = apiService;
        setLayout(new BorderLayout());
        model = new DefaultTableModel(new Object[]{"예약 번호", "고객", "차량",
            "대여 시작일", "반납 예정일", "예상 요금", "상태", "결제 상태"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        refreshView();
    }

    public void refreshView() {
        model.setRowCount(0);
        for (Rental r : apiService.getRentals()) {
            model.addRow(new Object[]{r.getId(), r.getCustomerName(), r.getCarName(),
                r.getStartDate(), r.getExpectedReturnDate(), r.getExpectedPrice() + "원",
                r.getStatus(), r.getPaymentStatus()});
        }
    }
}
