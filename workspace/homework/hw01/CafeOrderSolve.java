package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.

        // 입력 변수
        int menu = 0;
        int count = 0;

        // 출력 변수
        int totalCost = 0;
        int discountCost = 0;
        int finalCost = 0;

        // 고정 변수
        int[] arr = {0, 3000, 3500, 4000};
        int discountStart = 15000;
        int discountRate = 10;

        while (true) {
            // 메뉴판 출력
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");

            // 메뉴 번호 입력
            System.out.print("메뉴 번호 입력: ");
            menu = scanner.nextInt();

            // 예외 처리
            if (!(0 <= menu && menu < arr.length)) {
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;
            }

            // 주문 종료
            if (menu == 0) {
                break;
            }

            // 수량 입력
            System.out.print("수량 입력: ");
            count = scanner.nextInt();

            // 예외 처리
            if (count < 1) {
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }

            // 총 주문 금액 계산
            totalCost += arr[menu] * count;
        }

        // 할인 금액 계산
        if (totalCost >= discountStart) {
            discountCost = (int) (totalCost * (discountRate / 100.0));
        }

        // 최종 결제 금액 계산
        finalCost = totalCost - discountCost;

        // 최종 출력
        System.out.printf("총 주문 금액: %d원\n", totalCost);
        System.out.printf("할인 금액: %d원\n", discountCost);
        System.out.printf("최종 결제 금액: %d원\n", finalCost);
    }
}
