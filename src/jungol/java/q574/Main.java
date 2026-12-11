package jungol.java.q574;

import java.util.Scanner;

public class Main {
    public static int getMax(int n1, int n2, int n3) {
        if (n1 < n2) {
            if (n2 < n3) {
                return n3;
            } else {
                return n2;
            }
        } else {
            if (n1 < n3) {
                return n3;
            } else {
                return n1;
            }
        }
    }

    public static int getMaxArr(int[] ar) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < ar.length; i++) {
            if (max < ar[i]) {
                max = ar[i];
            }
        }

        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n1 = sc.nextInt();
//        int n2 = sc.nextInt();
//        int n3 = sc.nextInt();
//        System.out.println(n1 + " " + n2 + " " + n3);
//
//        int max = getMax(n1, n2, n3);
//        System.out.println(max);


        // 2. --------------------------------
        int[] ar = new int[3];
        for (int i = 0; i < ar.length; i++) {
            ar[i] = sc.nextInt();
        }

        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i] + " ");
        }

        int max = getMaxArr(ar);
        System.out.println(max);
    }
}