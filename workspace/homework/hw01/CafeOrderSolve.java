package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int total = 0;
        while(true){
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");

            System.out.print("메뉴 번호 입력: ");
            int menu = scanner.nextInt();

            if (menu == 0) {
                break;
            }

            if (menu < 0 || menu > 3){
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;
            }

            int price = 0;
            switch (menu) {
                case 1:
                    price = 3000;
                    break;
                case 2:
                    price = 3500;
                    break;
                case 3:
                    price = 4000;
                    break;
            }
            System.out.print("수량 입력: ");
            int quantity = scanner.nextInt();

            if (quantity < 1) {
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }
            total += price * quantity;
        }

        int discount = 0;
        if(total >= 15000){
            discount = (int) (total * 0.1);
        }
        int finalPrice = total - discount;

        System.out.println("총 주문 금액: " + total + "원");
        System.out.println("할인 금액: " + discount + "원");
        System.out.println("최종 결제 금액: " + finalPrice + "원");
    }
}
