package ch08;

public class ForSolve {
    public static void main(String[] args) {
        int sum1 = 0, sum2 = 0, sum3 = 0;

        // 1~100 합계 | N(N+1)/2
        for (int i = 1; i <= 100; i++) {
            sum1 += i;
        }

        // 1~100 홀수 합계 | N^2 (홀수 50개, (N+1)/2)
        for (int i = 1; i <= 100; i += 2) {
            sum2 += i;
        }

        // 1~100 짝수 합계 | N(N+1) (짝수 50개, N/2)
        for (int i = 2; i <= 100; i += 2) {
            sum3 += i;
        }

        // 출력
        System.out.printf("1) %d\n2) %d\n3) %d", sum1, sum2, sum3);
    }
}
