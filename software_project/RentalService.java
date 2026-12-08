
package software_project;

import java.util.ArrayList;

public class RentalService {

    private ArrayList<Rental> rentals = new ArrayList<>();
    private CarService carService;
    private int nextRentalId = 1;

    public RentalService(CarService carService) {
        this.carService = carService;
    }

    // 차량 렌트 및 대여 기록 저장
    public Rental rentCar(int carId, String customerName,
                          int days) {

        Car car = carService.findCar(carId);

        if (car == null || !car.isAvailable()
                || days <= 0 || customerName.trim().isEmpty()) {
            return null;
        }

        if (!carService.rentCar(carId)) {
            return null;
        }

        Rental rental = new Rental(
            nextRentalId++, car, customerName, days
        );

        rentals.add(rental);

        return rental;
    }

    // 대여 번호 검색
    public Rental findRental(int rentalId) {

        for (Rental rental : rentals) {
            if (rental.getRentalId() == rentalId) {
                return rental;
            }
        }

        return null;
    }

    // 차량 반납
    public boolean returnCar(int rentalId) {

        Rental rental = findRental(rentalId);

        if (rental == null || rental.isReturned()) {
            return false;
        }

        if (!rental.getCar().returnCar()) {
            return false;
        }

        rental.completeReturn();

        return true;
    }

    // 전체 대여 기록 조회
    public void showRentals() {

        System.out.println("=== 대여 기록 ===");

        if (rentals.isEmpty()) {
            System.out.println("대여 기록이 없습니다.");
            return;
        }

        for (Rental rental : rentals) {
            rental.printInfo();
        }
    }
    public ArrayList<Rental> getRentals() {
        return new ArrayList<>(rentals);
    }
}
