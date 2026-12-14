package jungol.java.q31831;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

//        1.--------------------
//        System.out.printf("%.0f",power(a,b));

//        2.---------------------
        double ret = power(a,b);
        System.out.printf("%.0f", ret);
    }

//    1.-------------
//    static double power(int a, int b) {
//        return Math.pow(a, b);
//        }

//    2.------------------------
    static double power(int a, int b) {
        double ret = a;

        if(b==0) {
            ret = 1;
        } else {
            for(int i=1; i<b; i++) {
                ret *= a;
            }
        }
        return ret;
    }
}