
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
}
