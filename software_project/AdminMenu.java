
package software_project;

import java.util.Scanner;

public class AdminMenu {

    private CarService carService;
    private Scanner sc;

    public AdminMenu(CarService carService, Scanner sc) {
        this.carService = carService;
        this.sc = sc;
    }

    public void showMenu() {

        while (true) {

            System.out.println("\n=== 관리자 메뉴 ===");
            System.out.println("1. 차량 목록 조회");
            System.out.println("2. 차종별 가격 변경");
            System.out.println("3. 신규 차량 등록");
            System.out.println("4. 차량 재고 추가");
            System.out.println("5. 차량 재고 감소");
            System.out.println("6. 전체 차량 현황");
            System.out.println("0. 메인 메뉴로 돌아가기");

            int menu = readInt("메뉴 선택: ");

            switch (menu) {

                case 1:
                    carService.showCars();
                    break;

                case 2:
                    changePrice();
                    break;

                case 3:
                    registerCar();
                    break;

                case 4:
                    addStock();
                    break;

                case 5:
                    removeStock();
                    break;

                case 6:
                    carService.showStatistics();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("잘못된 메뉴입니다.");
            }
        }
    }

    // 차종별 가격 변경
    private void changePrice() {

        carService.showCars();

        System.out.print("변경할 차종: ");
        String carType = sc.nextLine().trim();

        int price = readInt("새로운 일일 요금: ");

        if (carService.updatePrice(carType, price)) {
            System.out.println("가격 변경이 완료되었습니다.");
        } else {
            System.out.println("가격 변경에 실패했습니다.");
        }
    }

    // 신규 차량 등록
    private void registerCar() {

        int id = readInt("차량 번호: ");

        System.out.print("차량 이름: ");
        String name = sc.nextLine().trim();

        System.out.print("차종: ");
        String type = sc.nextLine().trim();

        int price = readInt("일일 요금: ");
        int quantity = readInt("전체 차량 수: ");

        if (carService.addCar(id, name, type, price, quantity)) {

            System.out.println("차량 등록이 완료되었습니다.");
            System.out.println("적용된 일일 요금: "
                + carService.findCar(id).getDailyPrice() + "원");

        } else {
            System.out.println("차량 등록에 실패했습니다.");
        }
    }

    // 차량 재고 추가
    private void addStock() {

        carService.showCars();

        int id = readInt("차량 번호: ");
        int quantity = readInt("추가할 수량: ");

        if (carService.addStock(id, quantity)) {
            System.out.println("재고 추가가 완료되었습니다.");
        } else {
            System.out.println("재고 추가에 실패했습니다.");
        }
    }

    // 차량 재고 감소
    private void removeStock() {

        carService.showCars();

        int id = readInt("차량 번호: ");
        int quantity = readInt("감소할 수량: ");

        if (carService.removeStock(id, quantity)) {
            System.out.println("재고 감소가 완료되었습니다.");
        } else {
            System.out.println("재고 감소에 실패했습니다.");
            System.out.println("차량 번호와 대여 가능 수량을 확인하세요.");
        }
    }

    // 숫자 입력 예외 처리
    private int readInt(String message) {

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
