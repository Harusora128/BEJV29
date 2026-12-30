package ch08;

public class WhileSalaryTest {
    public void main(String[] args) {
        int month = 1;
        int salary = 1;

        while (salary < 100000000) {
            salary *= 2;
            month++;
        }

        System.out.printf("%d달의 월급 %d\n", month, salary);
    }
}
