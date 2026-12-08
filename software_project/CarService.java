
package software_project;

import java.util.ArrayList;

public class CarService {

    private ArrayList<Car> cars = new ArrayList<>();

    // 초기 차량 등록
    public CarService() {
        cars.add(new Car(1, "아반떼", "준중형", 50000, 3));
        cars.add(new Car(2, "쏘나타", "중형", 70000, 2));
        cars.add(new Car(3, "그랜저", "대형", 100000, 1));
        cars.add(new Car(4, "카니발", "승합", 120000, 0));
    }

    // 전체 차량 목록 출력
    public void showCars() {
        System.out.println("=== 차량 목록 ===");

        for (Car car : cars) {
            car.printInfo();
        }
    }

    // 차량 번호로 검색
    public Car findCar(int carId) {
        for (Car car : cars) {
            if (car.getCarId() == carId) {
                return car;
            }
        }
        return null;
    }

    // 차량 렌트 처리
    public boolean rentCar(int carId) {
        Car car = findCar(carId);

        if (car == null) {
            return false;
        }

        return car.rentCar();
    }
    

    // 차종별 가격 변경
    public boolean updatePrice(String carType, int newPrice) {

        if (newPrice <= 0) {
            return false;
        }

        boolean updated = false;

        for (Car car : cars) {
            if (car.getCarType().equalsIgnoreCase(carType.trim())) {
                car.setDailyPrice(newPrice);
                updated = true;
            }
        }

        return updated;
    }

    // 신규 차량 등록
    public boolean addCar(int carId, String carName,
                          String carType, int dailyPrice,
                          int quantity) {

        if (carId <= 0 || findCar(carId) != null
                || carName.trim().isEmpty()
                || carType.trim().isEmpty()
                || dailyPrice <= 0 || quantity < 0) {
            return false;
        }

        // 기존 차종이라면 동일한 가격 적용
        for (Car car : cars) {
            if (car.getCarType().equalsIgnoreCase(carType.trim())) {
                dailyPrice = car.getDailyPrice();
                break;
            }
        }

        cars.add(new Car(carId, carName.trim(), carType.trim(),
                         dailyPrice, quantity));

        return true;
    }

    // 차량 재고 추가
    public boolean addStock(int carId, int quantity) {

        Car car = findCar(carId);

        if (car == null) {
            return false;
        }

        return car.addStock(quantity);
    }

    // 차량 재고 감소
    public boolean removeStock(int carId, int quantity) {

        Car car = findCar(carId);

        if (car == null) {
            return false;
        }

        return car.removeStock(quantity);
    }

    // 전체 차량 현황 조회
    public void showStatistics() {

        long total = 0;
        long available = 0;
        long rented = 0;

        for (Car car : cars) {
            total += car.getTotalQuantity();
            available += car.getAvailableQuantity();
            rented += car.getRentedQuantity();
        }

        System.out.println("=== 전체 차량 현황 ===");
        System.out.println("등록된 차량 모델: " + cars.size());
        System.out.println("전체 차량 수: " + total + "대");
        System.out.println("대여 가능 차량: " + available + "대");
        System.out.println("대여 중인 차량: " + rented + "대");
    }
    
    public ArrayList<Car> getCars() {
        return new ArrayList<>(cars);
    }

}
