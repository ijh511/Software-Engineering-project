package com.carrental.frontend.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.carrental.frontend.model.Car;
import com.carrental.frontend.model.Rental;

/*
 * 현재는 화면 테스트를 위한 임시 데이터 서비스입니다.
 * 실제 백엔드 연동 시 이 클래스의 메서드를 REST API 호출로 교체하면 됩니다.
 */
public class ApiService {
    private static final ApiService INSTANCE = new ApiService();

    private final List<Car> cars = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();
    private int nextRentalId = 1001;

    private ApiService() {
        cars.add(new Car(1, "쏘나타", "중형", 80000, 3, 3, "운행 가능"));
        cars.add(new Car(2, "아반떼", "준중형", 60000, 4, 4, "운행 가능"));
        cars.add(new Car(3, "카니발", "승합", 120000, 2, 2, "운행 가능"));
    }

    public static ApiService getInstance() { return INSTANCE; }

    public List<Car> getCars() { return Collections.unmodifiableList(cars); }
    public List<Rental> getRentals() { return Collections.unmodifiableList(rentals); }

    public int getAvailableCarCount() {
        return cars.stream().mapToInt(Car::getAvailableCount).sum();
    }

    public int getActiveRentalCount() {
        return (int) rentals.stream().filter(r -> r.getActualReturnDate() == null).count();
    }

    public int calculatePrice(Car car, LocalDate start, LocalDate end) {
        long days = ChronoUnit.DAYS.between(start, end);
        if (days < 1) throw new IllegalArgumentException("대여 기간을 확인해 주세요.");
        return Math.toIntExact(days * car.getDailyPrice());
    }

    public Rental createRental(String customerName, Car car,
                               LocalDate start, LocalDate end) {
        if (customerName == null || customerName.trim().isEmpty())
            throw new IllegalArgumentException("고객 이름을 입력해 주세요.");
        if (start.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("대여 시작일은 오늘 이후로 입력해 주세요.");
        if (!end.isAfter(start))
            throw new IllegalArgumentException("반납일은 대여 시작일보다 늦어야 합니다.");
        if (car.getAvailableCount() <= 0)
            throw new IllegalStateException("대여 가능한 차량이 없습니다.");

        Rental rental = new Rental(nextRentalId++, customerName.trim(), car,
                start, end, calculatePrice(car, start, end));
        rentals.add(rental);
        car.decreaseAvailableCount();
        return rental;
    }

    public void returnRental(int rentalId) {
        for (Rental rental : rentals) {
            if (rental.getId() == rentalId && rental.getActualReturnDate() == null) {
                rental.completeReturn(rental.getExpectedPrice());
                rental.getCar().increaseAvailableCount();
                return;
            }
        }
        throw new IllegalArgumentException("반납할 예약을 찾을 수 없습니다.");
    }

    public void updateDailyPrice(int carId, int newPrice) {
        for (Car car : cars) {
            if (car.getId() == carId) {
                if (newPrice <= 0) throw new IllegalArgumentException("대여료는 0보다 커야 합니다.");
                car.setDailyPrice(newPrice);
                return;
            }
        }
        throw new IllegalArgumentException("차량을 찾을 수 없습니다.");
    }
}
