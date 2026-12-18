package jungol.java.q561;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];
        for(int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int max = 0;
        int min = 100000;

        for(int i=0; i<arr.length; i++) {
            if(max<arr[i] && arr[i]<100) {
                max = arr[i];
            } else {
                max = 100;
            }
            if(min>arr[i] && arr[i]>=100) {
                min = arr[i];
            }
        }
        if(max == 100000)
            max = 100;
        if(min == 0)
            min = 100;

        System.out.print(max + " ");
        System.out.print(min);
    }
}
