package ch08;

public class ForGugudanAllTest {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            for (int j = 2; j <= 9; j++) {
                System.out.printf("%d x %d = %2d\t\t", j, i, j * i);
            }
            System.out.println();
        }
    }
}
