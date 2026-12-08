package com.carrental.frontend.model;

public class Car {
    private final int id;
    private final String name;
    private final String type;
    private int dailyPrice;
    private int availableCount;
    private final int totalCount;
    private String status;

    public Car(int id, String name, String type, int dailyPrice,
               int availableCount, int totalCount, String status) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.dailyPrice = dailyPrice;
        this.availableCount = availableCount;
        this.totalCount = totalCount;
        this.status = status;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getDailyPrice() { return dailyPrice; }
    public int getAvailableCount() { return availableCount; }
    public int getTotalCount() { return totalCount; }
    public String getStatus() { return status; }

    public void setDailyPrice(int dailyPrice) { this.dailyPrice = dailyPrice; }
    public void decreaseAvailableCount() {
        if (availableCount > 0) availableCount--;
    }
    public void increaseAvailableCount() {
        if (availableCount < totalCount) availableCount++;
    }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return name + " (" + type + ") - " + dailyPrice + "원/일";
    }
}
