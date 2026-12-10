package baekjoon.q2440;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int S = sc.nextInt();

        //1.-------------------
        for(int i=S; i>0; i--) {
            for(int j=0; j<i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //2.---------------
        for(int i=0; i<S; i++) {
            for(int j=S-i-1; j>=0; j--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
