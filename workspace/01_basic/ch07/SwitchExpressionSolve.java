package ch07;

public class SwitchExpressionSolve {
    public static void main(String[] args) {
        // ADMIN일 경우 "관리자 권한" 출력
        // USER일 경우 "일반 사용자" 출력
        // 둘 다 아닐 경우 "권한 없음" 출력
        String role = "ADMIN"; // "ADMIN" 또는 "USER"

        String roleResult = switch (role) {
            case "ADMIN" -> "관리자 권한";
            case "USER" -> "일반 사용자";
            default -> "권한 없음";
        };

        // SUN, SAT 경우 "주말" 출력
        // MON, TUE, WED, THU, FRI "평일" 출력
        // 그 밖의 경우 "알 수 없음" 출력
        String day = "SUN"; // SUN, MON, TUE, WED, THU, FRI, SAT

        String dayResult = switch (day) {
            case "SUN", "SAT" -> "주말";
            case "MON", "TUE", "WED", "THU", "FRI" -> "평일";
            default -> "알 수 없음";
        };

        // 1이면 "하나"
        // 2이면 "둘"
        // 나머지는 "기타" 출력
        int number = 2; // 1 또는 2

        String numberResult = switch (number) {
            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };

        // 단, 앞의 퀴즈와 다르게 Switch Expression 식으로 작성할 것
        String result = roleResult + ", " + dayResult + ", " + numberResult;
        System.out.println(result);
    }
}
