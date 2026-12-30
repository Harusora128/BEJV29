package ch08;

public class ForStarTest {
    public static void main(String[] args) {
        star1();
        System.out.println();
        star2();
        System.out.println();
        star3();
        System.out.println();
        star4();
        System.out.println();
        star5();
    }

    static void star1() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= 5; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star2() {
        for (int j = 0; j <= 0; j++) {
            System.out.print("*");
        }
        System.out.println();

        for (int j = 0; j <= 1; j++) {
            System.out.print("*");
        }
        System.out.println();

        for (int j = 0; j <= 2; j++) {
            System.out.print("*");
        }
        System.out.println();

        for (int j = 0; j <= 3; j++) {
            System.out.print("*");
        }
        System.out.println();

        for (int j = 0; j <= 4; j++) {
            System.out.print("*");
        }
        System.out.println();
    }

    static void star3() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star4() {
        for (int i = 5; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star5() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5 - i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
