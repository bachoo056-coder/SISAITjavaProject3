package baekjoon.q2439;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int S = sc.nextInt();

        for(int i=0; i<S; i++) {
            // 공백 출력
            for(int j=0; j<S-i-1; j++) {
                System.out.print(" ");
            }

            // '*' 출력
            for(int j=0; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
