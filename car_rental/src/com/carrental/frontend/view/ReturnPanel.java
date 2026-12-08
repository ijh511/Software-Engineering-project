package com.carrental.frontend.view;

import java.awt.BorderLayout;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import com.carrental.frontend.model.Rental;
import com.carrental.frontend.service.ApiService;

public class ReturnPanel extends JPanel {
    private final ApiService apiService;
    private final Runnable refreshCallback;
    private final JComboBox<Rental> rentalBox = new JComboBox<>();

    public ReturnPanel(ApiService apiService, Runnable refreshCallback) {
        this.apiService = apiService;
        this.refreshCallback = refreshCallback;
        setLayout(new BorderLayout(10, 10));
        add(new JLabel("반납할 예약을 선택하세요."), BorderLayout.NORTH);

        rentalBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                if (value instanceof Rental r)
                    setText("예약 " + r.getId() + " / " + r.getCustomerName() + " / " + r.getCarName());
                return this;
            }
        });
        add(rentalBox, BorderLayout.CENTER);

        JButton returnButton = new JButton("차량 반납하기");
        add(returnButton, BorderLayout.SOUTH);
        returnButton.addActionListener(e -> returnCar());
        refreshView();
    }

    public void refreshView() {
        rentalBox.removeAllItems();
        for (Rental rental : apiService.getRentals())
            if (rental.getActualReturnDate() == null) rentalBox.addItem(rental);
    }

    private void returnCar() {
        Rental rental = (Rental) rentalBox.getSelectedItem();
        if (rental == null) {
            JOptionPane.showMessageDialog(this, "반납할 예약이 없습니다.");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
            "선택한 차량을 반납하시겠습니까?", "반납 확인", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            try {
                apiService.returnRental(rental.getId());
                JOptionPane.showMessageDialog(this, "반납이 완료되었습니다.");
                refreshCallback.run();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }
    }
}
