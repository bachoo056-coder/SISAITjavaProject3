package chap1.p67;

import java.math.BigDecimal;

public class AccuracyExample2 {
    public static void main(String[] args) {
        int apple = 1;
        int totalpieces = apple * 10;
        int number = 7;
        int temp = totalpieces - number;
        System.out.println(temp/10.0);

        BigDecimal piece = new BigDecimal("0.1");
        BigDecimal used = piece.multiply(BigDecimal.valueOf(number));
        System.out.println(BigDecimal.ONE.subtract(used));

    }
}
