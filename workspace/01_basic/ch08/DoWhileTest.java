package ch08;

import java.util.Scanner;

public class DoWhileTest {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int menu;

        do{
            System.out.println("=== 메뉴 ===");
            System.out.println("1. 아메리카노");
            System.out.println("2. 카페라떼");
            System.out.println("0. 종료");
            System.out.print("매뉴 선택: "); // 교안에서는 println이 사용됐지만 이 경우에는 줄바꿈을 하지 않는게 더 자연스럽다.
            menu = scanner.nextInt();

            switch (menu){
                case 1 -> System.out.println("아메리카노를 주문합니다.");
                case 2 -> System.out.println("카페라떼를 주문합니다.");
                case 0-> System.out.println("프로그램을 종료합니다.");
                default -> System.out.println("잘못된 메뉴입니다. 다시 선택해 주세요.");

            }
        }while(menu != 0); // while (menu != 0 && menu != 1 && menu != 2); 쓰는게 더 프로그램상 자연스럽다
    }
}
