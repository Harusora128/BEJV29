package ch08;

public class WhileDiceTest {
    public void main(String[] args) {
        int num = 0;
        int count = 0;

        while (num != 6) {
            num = (int) (Math.random() * 6) + 1;
            count++;
        }

        System.out.printf("count: %d, 주사위: %d", count, num);
    }
}
