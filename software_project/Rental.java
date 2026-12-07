
package software_project;

public class Rental {

    private int rentalId;
    private Car car;
    private String customerName;
    private int days;
    private long totalPrice;
    private boolean returned;

    // 생성자
    public Rental(int rentalId, Car car,
                  String customerName, int days) {

        this.rentalId = rentalId;
        this.car = car;
        this.customerName = customerName;
        this.days = days;
        this.totalPrice = (long) car.getDailyPrice() * days;
        this.returned = false;
    }

    public int getRentalId() {
        return rentalId;
    }

    public Car getCar() {
        return car;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getDays() {
        return days;
    }

    public long getTotalPrice() {
        return totalPrice;
    }

    public boolean isReturned() {
        return returned;
    }

    // 반납 완료 처리
    public void completeReturn() {
        returned = true;
    }

    // 대여 정보 출력
    public void printInfo() {
        System.out.println(
            "대여 번호: " + rentalId
            + " | 고객: " + customerName
            + " | 차량: " + car.getCarName()
            + " | 대여 기간: " + days + "일"
            + " | 금액: " + totalPrice + "원"
            + " | 상태: " + (returned ? "반납 완료" : "대여 중")
        );
    }
}
