package ch08;

public class WhileTest {
    public void main(String[] args) {
        // Accumulate from 1 to 5
        int current = 1;
        int target = 5;

        int sum = 0;

        while (current <= target) {
            sum += current;
            System.out.printf("i: = %d, sum = %d\n", current, sum);
            current++;
        }

        System.out.println(sum);
    }
}
