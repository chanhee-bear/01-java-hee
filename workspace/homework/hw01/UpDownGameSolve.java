package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int answer = (int) (Math.random() * 50) + 1;
        int count = 0;

        while (true) {
            System.out.print("1~50 사이 숫자 입력: ");
            int input = scanner.nextInt();

            if (input < 1 || input > 50) {
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
                continue;
            }
            count++; // continue를 씀으로 인해서 else를 안써도 괜찮다.

            if (input < answer){
                System.out.println("UP");
            }
            else if (input > answer) {
                System.out.println("DOWN");
            }
            else {
                System.out.println("정답입니다! " + count + "번 만에 맞혔습니다.");
                break;
            }
        }
    }
}