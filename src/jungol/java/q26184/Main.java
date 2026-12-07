package jungol.java.q26184;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        int W = sc.nextInt();
//        while(true) {
//            int p = sc.nextInt();
//
//            if(p != W) {
//                System.out.print("Wrong\n");
//            }
//            else if(p == W) {
//                System.out.print("Correct");
//                break;
//            }
//        }


        String w = sc.next();
        for (;;) {
            String p = sc.next();

            if (w.equals(p)) {
                System.out.println("Correct");
                break;
            } else {
                System.out.println("Wrong");
            }
        }
    }
}
