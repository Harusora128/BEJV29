package ch09;

public class ScoreTest {
    public static void main(String[] args) {
        // 하루
        int haruKor = 100;
        int haruEng = 90;
        int haruMath = 85;

        // 나무
        int namuKor = 90;
        int namuEng = 80;
        int namuMath = 75;

        int haruSum = haruKor + haruEng + haruMath;
        double haruAvg = haruSum / 3.0;
        haruAvg = Math.round(haruAvg * 10) / 10.0;

        System.out.printf("하루의 총점: %d, 하루의 평균: %.1f\n", haruSum, haruAvg);

        int namuSum = namuKor + namuEng + namuMath;
        double namuAvg = namuSum / 3.0;
        namuAvg = Math.round(namuAvg * 10) / 10.0;

        System.out.printf("나무의 총점: %d, 나무의 평균: %.1f\n", namuSum, namuAvg);

        // 총점
        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (2.0 * 3);
        totalAvg = Math.round(totalAvg * 10) / 10.0;

        System.out.printf("전체 총점: %d, 전체 평균: %.1f\n", totalSum, totalAvg);
    }
}
