package ch08;

public class ForSalaryTest {
    public void main(String[] args) {
        // 첫 달 1원, 매달 두배씩 증가, 3년째?
        long salary = 1;

        for (int month = 1; month < 36; month++) {
            System.out.printf("%d개월차 급여: %d\n", month, salary);
            salary *= 2;
        }

        System.out.printf("3년차 급여: %d\n", salary);
    }
}
