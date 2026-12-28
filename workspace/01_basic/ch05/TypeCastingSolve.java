package ch05;

public class TypeCastingSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] 자동 형변환 ===");
        int score = 95;
        // [문제 1] 정수 score를 double 변수 doubleScore에 자동 형변환하여 대입하고 출력하세요.
        double doubleScore = score;
        System.out.println("doubleScore: " + doubleScore);

        System.out.println("\n=== [문제 2] 강제 형변환 ===");
        double avg = 87.9;
        // [문제 2] 실수 avg를 int로 강제 형변환하여 소수점을 버린 값을 출력하세요.
        int intAvg = (int) avg;
        System.out.println("intAvg: " + intAvg);

        System.out.println("\n=== [문제 3] 문자와 정수의 형변환 ===");
        char ch = 'A';
        // [문제 3] 문자 'A'의 유니코드 정수값을 int 변수 code에 저장하여 출력하세요.
        int code = ch;
        System.out.println("'A'의 코드값: " + code);
    }
}
