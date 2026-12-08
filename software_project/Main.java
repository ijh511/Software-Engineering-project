
package software_project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CarService carService = new CarService();
        RentalService rentalService =
                new RentalService(carService);

        AdminMenu adminMenu = new AdminMenu(carService, sc);
        
        while (true) {

        	System.out.println("\n=== 렌터카 관리 시스템 ===");
        	System.out.println("1. 차량 목록 조회");
        	System.out.println("2. 차량 렌트");
        	System.out.println("3. 차량 반납 및 결제");
        	System.out.println("4. 대여 기록 조회");
        	System.out.println("5. 관리자 메뉴");
        	System.out.println("0. 프로그램 종료");

            int menu = readInt(sc, "메뉴 선택: ");

            switch (menu) {

                case 1:
                    carService.showCars();
                    break;

                case 2:
                    carService.showCars();

                    int carId = readInt(sc, "렌트할 차량 번호: ");

                    Car car = carService.findCar(carId);

                    if (car == null) {
                        System.out.println("존재하지 않는 차량입니다.");
                        break;
                    }

                    if (!car.isAvailable()) {
                        System.out.println("재고가 부족합니다.");
                        break;
                    }

                    System.out.print("고객 이름: ");
                    String customerName = sc.nextLine().trim();

                    int days = readInt(sc, "대여 기간(일): ");

                    if (days <= 0 || customerName.isEmpty()) {
                        System.out.println("잘못된 입력입니다.");
                        break;
                    }

                    Rental rental = rentalService.rentCar(
                        carId, customerName, days
                    );

                    if (rental != null) {

                        System.out.println("렌트가 완료되었습니다.");
                        System.out.println("대여 번호: "
                                + rental.getRentalId());
                        System.out.println("차량: "
                                + car.getCarName());
                        System.out.println("예상 결제 금액: "
                                + rental.getTotalPrice() + "원");
                        System.out.println("남은 재고: "
                                + car.getAvailableQuantity() + "대");

                    } else {
                        System.out.println("렌트에 실패했습니다.");
                    }

                    break;

                case 3:
                    rentalService.showRentals();

                    int rentalId = readInt(sc, "반납할 대여 번호: ");

                    Rental returnRental =
                            rentalService.findRental(rentalId);

                    if (returnRental == null) {
                        System.out.println("대여 기록이 없습니다.");
                        break;
                    }

                    if (returnRental.isReturned()) {
                        System.out.println("이미 반납된 차량입니다.");
                        break;
                    }

                    System.out.println("반납 차량: "
                            + returnRental.getCar().getCarName());

                    System.out.println("결제 금액: "
                            + returnRental.getTotalPrice() + "원");

                    System.out.print("결제하시겠습니까? (Y/N): ");
                    String payment = sc.nextLine().trim();

                    if (payment.equalsIgnoreCase("Y")) {

                        if (rentalService.returnCar(rentalId)) {
                            System.out.println("모의 결제가 완료되었습니다.");
                            System.out.println("차량 반납이 완료되었습니다.");
                            System.out.println("남은 재고: "
                                + returnRental.getCar()
                                    .getAvailableQuantity() + "대");
                        } else {
                            System.out.println("반납 처리에 실패했습니다.");
                        }

                    } else {
                        System.out.println("결제가 취소되었습니다.");
                    }

                    break;

                case 4:
                    rentalService.showRentals();
                    break;
                case 5:
                    adminMenu.showMenu();
                    break;    	
                case 0:
                    System.out.println("프로그램을 종료합니다.");
                    sc.close();
                    return;

                default:
                    System.out.println("잘못된 메뉴입니다.");
            }
        }
    }

    // 숫자 입력 예외 처리
    private static int readInt(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("숫자를 입력해 주세요.");
            }
        }
    }
}
