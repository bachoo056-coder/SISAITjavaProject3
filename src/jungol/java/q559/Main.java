package jungol.java.q559;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);

        double[] C = {0, 85.6, 79.5, 83.1, 80.0, 78.2, 75.2};

        int a = sc.nextInt();
        int b = sc.nextInt();

        double v = C[a]+C[b];
        System.out.printf("%.1f",v);
    }
}
