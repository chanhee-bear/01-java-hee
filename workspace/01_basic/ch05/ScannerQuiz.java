package ch05;

import java.util.Scanner;

// 완성본은 ch05.ScannerSolve.java로 작성하세요.
public class  ScannerQuiz {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] Scanner로 두 수의 합계와 평균 출력 ===");
        Scanner scanner = new Scanner(System.in);

        System.out.print("이름 입력: ");
        String name = scanner.nextLine();

        System.out.print("국어 점수 입력: ");
        int korean = scanner.nextInt();

        System.out.print("영어 점수 입력: ");
        int english = scanner.nextInt();

        int total = korean + english;
        double avg = total / 2.0;

        System.out.printf("%s님의 총점: %d, 평균: %.1f", name, total, avg);

        scanner.close();
    }
}

