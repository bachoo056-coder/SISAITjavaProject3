package jungol.java.q25441;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true) {
            int score = sc.nextInt();

            if(score<0 || score>100) {
                break;
            }

            if(score>=80) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }
        }
    }
}
