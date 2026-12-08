package software_project;

public class Car {

    private int carId;
    private String carName;
    private String carType;
    private int dailyPrice;
    private int totalQuantity;
    private int availableQuantity;

    // 생성자
    public Car(int carId, String carName, String carType,
               int dailyPrice, int totalQuantity) {
        this.carId = carId;
        this.carName = carName;
        this.carType = carType;
        this.dailyPrice = dailyPrice;
        this.totalQuantity = totalQuantity;
        this.availableQuantity = totalQuantity;
    }

    // Getter
    public int getCarId() {
        return carId;
    }

    public String getCarName() {
        return carName;
    }

    public String getCarType() {
        return carType;
    }

    public int getDailyPrice() {
        return dailyPrice;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    // 차량 가격 변경
    public void setDailyPrice(int dailyPrice) {
        if (dailyPrice <= 0) {
            throw new IllegalArgumentException("가격은 양수여야 합니다.");
        }
        this.dailyPrice = dailyPrice;
    }

    // 차량 대여 가능 여부
    public boolean isAvailable() {
        return availableQuantity > 0;
    }
    

    // 차량 렌트
    public boolean rentCar() {
        if (availableQuantity > 0) {
            availableQuantity--;
            return true;
        }
        return false;
    }

    // 차량 반납
    public boolean returnCar() {
        if (availableQuantity < totalQuantity) {
            availableQuantity++;
            return true;
        }
        return false;
    }


    // 차량 정보 출력
    public void printInfo() {
        System.out.println(
            carId + ". " + carName
            + " | 차종: " + carType
            + " | 일일 요금: " + dailyPrice + "원"
            + " | 재고: " + availableQuantity
            + "/" + totalQuantity
        );
    }

    // 차량 재고 추가
    public boolean addStock(int quantity) {
        if (quantity <= 0 ||
            quantity > Integer.MAX_VALUE - totalQuantity) {
            return false;
        }

        totalQuantity += quantity;
        availableQuantity += quantity;

        return true;
    }

    // 차량 재고 감소
    public boolean removeStock(int quantity) {
        if (quantity <= 0 || quantity > availableQuantity) {
            return false;
        }

        totalQuantity -= quantity;
        availableQuantity -= quantity;

        return true;
    }

    // 현재 대여 중인 차량 수
    public int getRentedQuantity() {
        return totalQuantity - availableQuantity;
    }

}


