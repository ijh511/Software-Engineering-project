package com.carrental.frontend.view;

import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import com.carrental.frontend.model.Car;
import com.carrental.frontend.service.ApiService;

public class ReservationPanel extends JPanel {
    private final ApiService apiService;
    private final Runnable refreshCallback;
    private final JTextField nameField = new JTextField();
    private final JTextField startField = new JTextField(LocalDate.now().plusDays(1).toString());
    private final JTextField endField = new JTextField(LocalDate.now().plusDays(3).toString());
    private final JComboBox<Car> carBox = new JComboBox<>();

    public ReservationPanel(ApiService apiService, Runnable refreshCallback) {
        this.apiService = apiService;
        this.refreshCallback = refreshCallback;
        setLayout(new GridLayout(5, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        add(new JLabel("고객 이름")); add(nameField);
        add(new JLabel("차량 선택")); add(carBox);
        add(new JLabel("대여 시작일 (yyyy-MM-dd)")); add(startField);
        add(new JLabel("반납 예정일 (yyyy-MM-dd)")); add(endField);

        JButton estimateButton = new JButton("예상 요금 계산");
        JButton reserveButton = new JButton("예약하기");
        add(estimateButton); add(reserveButton);

        estimateButton.addActionListener(e -> estimate());
        reserveButton.addActionListener(e -> reserve());
        refreshView();
    }

    public void refreshView() {
        carBox.removeAllItems();
        for (Car car : apiService.getCars())
            if (car.getAvailableCount() > 0) carBox.addItem(car);
    }

    private LocalDate[] readDates() {
        LocalDate start = LocalDate.parse(startField.getText().trim());
        LocalDate end = LocalDate.parse(endField.getText().trim());
        if (!end.isAfter(start)) throw new IllegalArgumentException("반납일은 시작일보다 늦어야 합니다.");
        return new LocalDate[]{start, end};
    }

    private void estimate() {
        try {
            Car car = (Car) carBox.getSelectedItem();
            if (car == null) throw new IllegalStateException("선택 가능한 차량이 없습니다.");
            LocalDate[] dates = readDates();
            JOptionPane.showMessageDialog(this,
                "예상 대여료: " + apiService.calculatePrice(car, dates[0], dates[1]) + "원");
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "날짜는 yyyy-MM-dd 형식으로 입력해 주세요.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "확인", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void reserve() {
        try {
            Car car = (Car) carBox.getSelectedItem();
            if (car == null) throw new IllegalStateException("선택 가능한 차량이 없습니다.");
            LocalDate[] dates = readDates();
            apiService.createRental(nameField.getText(), car, dates[0], dates[1]);
            JOptionPane.showMessageDialog(this, "예약이 완료되었습니다.");
            nameField.setText("");
            refreshCallback.run();
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "날짜는 yyyy-MM-dd 형식으로 입력해 주세요.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "예약 실패", JOptionPane.WARNING_MESSAGE);
        }
    }
}
