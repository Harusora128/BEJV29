package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.

        // 입력 변수
        int target = 1;

        do {
            if (!(1 <= target && target <= 10)) {
                System.out.println("1~10 사이의 숫자를 입력해 주세요.");
            }

            System.out.print("피라미드 층수 입력 (1~10): ");
            target = scanner.nextInt();
        } while (!(1 <= target && target <= 10));

        for (int i = 0; i < target; i++) {
            for (int j = 1; j < target - i; j++) {
                System.out.printf(" ");
            }

            for (int j = 0; j < i * 2 + 1; j++) {
                System.out.printf("*");
            }
            System.out.println();
        }
    }
}
