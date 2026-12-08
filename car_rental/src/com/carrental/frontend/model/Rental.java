package com.carrental.frontend.model;

import java.time.LocalDate;

public class Rental {
    private final int id;
    private final String customerName;
    private final Car car;
    private final LocalDate startDate;
    private final LocalDate expectedReturnDate;
    private final int expectedPrice;
    private LocalDate actualReturnDate;
    private int finalPrice;
    private String status;
    private String paymentStatus;

    public Rental(int id, String customerName, Car car, LocalDate startDate,
                  LocalDate expectedReturnDate, int expectedPrice) {
        this.id = id;
        this.customerName = customerName;
        this.car = car;
        this.startDate = startDate;
        this.expectedReturnDate = expectedReturnDate;
        this.expectedPrice = expectedPrice;
        this.status = "대여 중";
        this.paymentStatus = "결제 대기";
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public Car getCar() { return car; }
    public String getCarName() { return car.getName(); }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getExpectedReturnDate() { return expectedReturnDate; }
    public LocalDate getActualReturnDate() { return actualReturnDate; }
    public int getExpectedPrice() { return expectedPrice; }
    public int getFinalPrice() { return finalPrice; }
    public String getStatus() { return status; }
    public String getPaymentStatus() { return paymentStatus; }

    public void completeReturn(int amount) {
        actualReturnDate = LocalDate.now();
        finalPrice = amount;
        status = "반납 완료";
        paymentStatus = "결제 완료";
    }
}
