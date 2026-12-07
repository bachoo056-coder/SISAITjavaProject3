package jungol.java.q26880;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] T = new int[5];

        for (int i = 0; i < T.length; i++) {
            T[i] = sc.nextInt();
        }

        for(int i=T.length-1; i>=0; i--) {
            System.out.print(T[i]+" ");
        }
    }
}