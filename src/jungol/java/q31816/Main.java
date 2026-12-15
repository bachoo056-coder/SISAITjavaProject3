package jungol.java.q31816;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        int cou = 0;


        while(true) {
            int N = sc.nextInt();
            if( N<0 || N>100) {
                break;
            }
            sum += N;
            cou++;
        }

        System.out.println("sum : "+sum);
        System.out.printf("avg : %.1f", (double) sum/cou);
    }
}