package chap4.p65;

import java.util.Scanner;
import java.util.Random;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] number = new int[3];
        Random random = new Random();

        //1.중복 없이 난수
        boolean eq;
        do {
            eq = false;
            for (int i = 0; i < number.length; i++) {
                number[i] = random.nextInt(9) + 1;
            }

            for (int i = 0; i < number.length; i++) {
                System.out.print(number[i] + " ");
            }
            System.out.println();


            if (number[0] == number[1] || number[1] == number[2]
                    || number[0] == number[2]) {
                eq = true;
            }
        } while (eq);

        //2. 입력
        int[] input = new int[3];

        while (true) {
            System.out.print("Input number...");
            for (int i = 0; i < input.length; i++) {
                input[i] = sc.nextInt();
            }

            // strike / ball check
            int strike = 0;
            int ball = 0;

            for (int i = 0; i < number.length; i++) {
                for (int j = 0; j < number.length; j++) {
                    if (number[i] == input[j]) {
                        if (i == j) {
                            strike++;
                        } else {
                            ball++;
                        }
                    }
                }
            }

            // print strike/ball
            System.out.println("strike : " + strike + ", ball : " + ball);

            // exit condition
            if(strike == 3) {
                System.out.println("Good Game!");
                break;
            }
        }
    }
}
