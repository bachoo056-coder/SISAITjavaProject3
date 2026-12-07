package jungol.java.q572;

import java.util.Scanner;

public class Main {
    public double getA(int r) {
        double result = r*r*3.14;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        Main area = new Main();
        double result = area.getA(r);

        System.out.printf("%.2f",result);
    }
}
