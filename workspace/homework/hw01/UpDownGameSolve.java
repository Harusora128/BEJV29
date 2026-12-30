package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.

        // 입력 변수
        int answer = 0;

        // 출력 변수
        int count = 0;

        // 난수 생성
        int target = (int) (Math.random() * 50) + 1;
        while (true) {
            // 숫자 입력
            System.out.print("1~50 사이 숫자 입력: ");
            answer = scanner.nextInt();

            // 예외 처리
            if (!(1 <= answer && answer <= 50)) {
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
                continue;
            }

            // 횟수 증가
            count++;

            // 대답 출력
            if (answer == target) {
                // 대답이 정답이라면
                System.out.printf("정답입니다! %d번 만에 맞혔습니다.", count);
                break;
            } else if (answer < target) {
                // 대답이 정답보다 작다면
                System.out.println("UP");
            } else if (answer > target) {
                // 대답이 정답보다 크다면
                System.out.println("DOWN");
            }
        }
    }
}
