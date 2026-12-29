package ch07;

// [문제] 시험 점수(score)에 따른 학점을 출력하는 코드를 작성하세요.
// 학점 기준:
// - 90점 이상 ~ 100점 이하: A
// - 80점 이상 ~ 89점 이하: B
// - 70점 이상 ~ 79점 이하: C
// - 60점 이상 ~ 69점 이하: D
// - 0점 이상 ~ 59점 이하: F
// - 그 외의 점수 (음수이거나 100점을 초과하는 경우): "올바르지 않은 점수입니다." 출력
public class IfSolve {
    public static void main(String[] args) {
        int score = 89;

        // 이곳에 코드를 작성하세요.
        String ans = "올바르지 않은 점수";

        if (100 >= score && score >= 90) {
            ans = "A";
        } else if (90 > score && score >= 80) {
            ans = "B";
        } else if (80 > score && score >= 70) {
            ans = "C";
        } else if (70 > score && score >= 60) {
            ans = "D";
        } else if (60 > score && score >= 0) {
            ans = "F";
        }

        System.out.printf("%d점은 %s입니다.", score, ans);
    }
}
