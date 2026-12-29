package ch06;

public class OperatorTest {
    public void main(String[] args) {
        int num1 = 5;
        int num2 = 28;
        int num3, num4;
        double num5;

        num3 = num2 * num1; // (est) 28 * 5 = 140
        num4 = num2 % num1; // (est) 28 % 5 = 3
        num5 = (double) num2 / num1; // (est) 28.0 / 5 = 5.6

        System.out.printf("%d * %d = %d\n", num2, num1, num3);
        System.out.printf("%d %% %d = %d\n", num2, num1, num4);
        System.out.printf("%d / %d = %.1f\n\n", num2, num1, num5);

        System.out.printf("++%d = %d\n", num1, ++num1); // (est) 6
        System.out.printf("%d++ = %d\n", num1, num1++); // (est) 6(7)
        System.out.printf("num1 = %d", num1);
    }
}
