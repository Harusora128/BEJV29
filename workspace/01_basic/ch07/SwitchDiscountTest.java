package ch07;

/*
 * A, 골드 등급, 50%
 * B, 실버 등급, 30%
 * C, 브론즈 등급, 10%
 * D, 일반 등급, 0%
 */


public class SwitchDiscountTest {
    public void main(String[] args) {
        int price = 10000;
        char grade = 'C';
        int discountRate = 0;
        int lastPrice = price;

        // if
//        if (grade == 'A') {
//            discountRate = 50;
//        } else if (grade == 'B') {
//            discountRate = 30;
//        } else if (grade == 'C') {
//            discountRate = 10;
//        }

        // switch
        switch (grade) {
            case 'A':
                discountRate = 50;
                break;
            case 'B':
                discountRate = 30;
                break;
            case 'C':
                discountRate = 10;
                break;
        }

        lastPrice = (int) (price * (1 - discountRate / 100.0));

        System.out.printf("회원님은 %c등급이므로 정상가 %d원에서 %d%% 할인된 가격 %d원 입니다.", grade, price, discountRate, lastPrice);
    }
}
