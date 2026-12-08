package jungol.java.q31818;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] T = new int[10];

        for(int i=0; i<T.length; i++) {
            T[i] = sc.nextInt();
        }

        int min = 1000;   //Integer.MAX_VALUE or T[0]

        for(int i=0; i<T.length; i++) {
            if(min > T[i]) {
                min = T[i];
            }
        }
        System.out.print(min);
    }
}
// Arrays.sort[T]; 배열정렬