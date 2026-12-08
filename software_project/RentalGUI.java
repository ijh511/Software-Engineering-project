
package software_project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RentalGUI extends JFrame {

    private CarService carService;
    private RentalService rentalService;

    private JTable carTable;
    private DefaultTableModel tableModel;

    private JLabel totalLabel;
    private JLabel availableLabel;
    private JLabel rentedLabel;

    public RentalGUI() {

        carService = new CarService();
        rentalService = new RentalService(carService);

        setTitle("렌터카 관리 시스템");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // 상단 제목
        JLabel title = new JLabel(
                "렌터카 관리 시스템",
                SwingConstants.CENTER
        );

        title.setFont(new Font("맑은 고딕", Font.BOLD, 28));
        title.setBorder(
                BorderFactory.createEmptyBorder(20, 0, 20, 0)
        );

        add(title, BorderLayout.NORTH);

        // 중앙 패널
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        // 차량 현황
        JPanel statisticsPanel = new JPanel(
                new GridLayout(1, 3, 10, 10)
        );

        totalLabel = new JLabel("", SwingConstants.CENTER);
        availableLabel = new JLabel("", SwingConstants.CENTER);
        rentedLabel = new JLabel("", SwingConstants.CENTER);

        statisticsPanel.add(totalLabel);
        statisticsPanel.add(availableLabel);
        statisticsPanel.add(rentedLabel);

        centerPanel.add(statisticsPanel, BorderLayout.NORTH);

        // 차량 목록 테이블
        String[] columns = {
            "차량 번호",
            "차량 이름",
            "차종",
            "일일 요금",
            "전체 수량",
            "대여 가능 수량"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        carTable = new JTable(tableModel);
        carTable.setRowHeight(35);

        carTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(carTable);

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // 하단 버튼
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton refreshButton = new JButton("새로고침");
        JButton rentButton = new JButton("차량 렌트");
        JButton returnButton = new JButton("차량 반납");
        JButton historyButton = new JButton("대여 기록");
        JButton adminButton = new JButton("관리자 메뉴");
        JButton exitButton = new JButton("종료");

        buttonPanel.add(refreshButton);
        buttonPanel.add(rentButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(historyButton);
        buttonPanel.add(adminButton);
        buttonPanel.add(exitButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // 버튼 이벤트
        refreshButton.addActionListener(e -> refreshTable());

        rentButton.addActionListener(e -> rentCar());

        returnButton.addActionListener(e -> returnCar());

        historyButton.addActionListener(e -> showRentalHistory());

        adminButton.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "관리자 기능 구현 예정")
        );

        exitButton.addActionListener(e -> dispose());

        refreshTable();
    }

    // 차량 목록 및 통계 갱신
    private void refreshTable() {

        tableModel.setRowCount(0);

        long total = 0;
        long available = 0;
        long rented = 0;

        for (Car car : carService.getCars()) {

            tableModel.addRow(new Object[] {
                car.getCarId(),
                car.getCarName(),
                car.getCarType(),
                car.getDailyPrice() + "원",
                car.getTotalQuantity(),
                car.getAvailableQuantity()
            });

            total += car.getTotalQuantity();
            available += car.getAvailableQuantity();
            rented += car.getRentedQuantity();
        }

        totalLabel.setText("전체 차량: " + total + "대");
        availableLabel.setText("대여 가능: " + available + "대");
        rentedLabel.setText("대여 중: " + rented + "대");
    }
    

    // 차량 렌트 기능
    private void rentCar() {

        int selectedRow = carTable.getSelectedRow();

        // 차량 선택 여부 확인
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "렌트할 차량을 선택해 주세요.");
            return;
        }

        // 선택한 차량 번호 가져오기
        int modelRow = carTable.convertRowIndexToModel(selectedRow);

        int carId = (int) tableModel.getValueAt(modelRow, 0);

        Car car = carService.findCar(carId);

        if (car == null) {
            JOptionPane.showMessageDialog(this,
                    "존재하지 않는 차량입니다.");
            return;
        }

        // 차량 재고 확인
        if (!car.isAvailable()) {
            JOptionPane.showMessageDialog(this,
                    "재고가 부족하여 렌트할 수 없습니다.");
            return;
        }

        // 고객 정보 입력창
        JTextField nameField = new JTextField();
        JTextField daysField = new JTextField();

        Object[] message = {
            "선택 차량: " + car.getCarName(),
            "일일 요금: " + car.getDailyPrice() + "원",
            "고객 이름:", nameField,
            "대여 기간(일):", daysField
        };

        int option = JOptionPane.showConfirmDialog(
                this,
                message,
                "차량 렌트",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        String customerName = nameField.getText().trim();

        try {

            int days = Integer.parseInt(
                    daysField.getText().trim()
            );

            if (customerName.isEmpty() || days <= 0) {
                JOptionPane.showMessageDialog(this,
                        "고객 이름과 대여 기간을 확인해 주세요.");
                return;
            }

            // 예상 결제 금액 계산
            long totalPrice = (long) car.getDailyPrice() * days;

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "차량: " + car.getCarName()
                    + "\n대여 기간: " + days + "일"
                    + "\n예상 결제 금액: " + totalPrice + "원"
                    + "\n\n렌트하시겠습니까?",
                    "렌트 확인",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            // Backend 렌트 기능 호출
            Rental rental = rentalService.rentCar(
                    carId, customerName, days
            );

            if (rental != null) {

                JOptionPane.showMessageDialog(this,
                        "렌트가 완료되었습니다."
                        + "\n대여 번호: " + rental.getRentalId()
                        + "\n고객 이름: " + customerName
                        + "\n차량: " + car.getCarName()
                        + "\n결제 예정 금액: "
                        + rental.getTotalPrice() + "원"
                );

                // 차량 목록 및 재고 갱신
                refreshTable();

            } else {
                JOptionPane.showMessageDialog(this,
                        "렌트에 실패했습니다.");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "대여 기간은 숫자로 입력해 주세요.");
        }
    }
    

    // 차량 반납 및 결제
    private void returnCar() {

        // 반납하지 않은 대여 기록만 가져오기
        java.util.ArrayList<Rental> activeRentals =
                new java.util.ArrayList<>();

        for (Rental rental : rentalService.getRentals()) {
            if (!rental.isReturned()) {
                activeRentals.add(rental);
            }
        }

        if (activeRentals.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "현재 대여 중인 차량이 없습니다.");
            return;
        }

        // 반납할 차량 선택 목록 생성
        String[] options = new String[activeRentals.size()];

        for (int i = 0; i < activeRentals.size(); i++) {

            Rental rental = activeRentals.get(i);

            options[i] = "대여 번호: " + rental.getRentalId()
                    + " | 고객: " + rental.getCustomerName()
                    + " | 차량: " + rental.getCar().getCarName();
        }

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "반납할 차량을 선택해 주세요.",
                "차량 반납",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (selected == null) {
            return;
        }

        Rental selectedRental = null;

        for (int i = 0; i < options.length; i++) {
            if (options[i].equals(selected)) {
                selectedRental = activeRentals.get(i);
                break;
            }
        }

        if (selectedRental == null) {
            return;
        }

        // 결제 확인
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "고객 이름: " + selectedRental.getCustomerName()
                + "\n차량: " + selectedRental.getCar().getCarName()
                + "\n대여 기간: " + selectedRental.getDays() + "일"
                + "\n결제 금액: "
                + selectedRental.getTotalPrice() + "원"
                + "\n\n결제 및 반납하시겠습니까?",
                "결제 확인",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Backend 반납 기능 호출
        if (rentalService.returnCar(
                selectedRental.getRentalId())) {

            JOptionPane.showMessageDialog(this,
                    "모의 결제가 완료되었습니다."
                    + "\n차량 반납이 완료되었습니다.");

            refreshTable();

        } else {
            JOptionPane.showMessageDialog(this,
                    "차량 반납에 실패했습니다.");
        }
    }


    // 전체 대여 기록 조회
    private void showRentalHistory() {

        String[] columns = {
            "대여 번호",
            "고객 이름",
            "차량 이름",
            "대여 기간",
            "결제 금액",
            "상태"
        };

        DefaultTableModel historyModel =
                new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Rental rental : rentalService.getRentals()) {

            historyModel.addRow(new Object[] {
                rental.getRentalId(),
                rental.getCustomerName(),
                rental.getCar().getCarName(),
                rental.getDays() + "일",
                rental.getTotalPrice() + "원",
                rental.isReturned() ? "반납 완료" : "대여 중"
            });
        }

        JTable historyTable = new JTable(historyModel);
        historyTable.setRowHeight(30);

        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.setPreferredSize(new Dimension(800, 300));

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "전체 대여 기록",
                JOptionPane.PLAIN_MESSAGE
        );
    }


    // GUI 실행
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            RentalGUI gui = new RentalGUI();
            gui.setVisible(true);
        });
    }
}
