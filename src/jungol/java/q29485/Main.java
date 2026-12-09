package jungol.java.q29485;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<5; i++) {
            String str = sc.next();

            //1.----------
            if(str.substring(0,1).equals("A") || str.substring(0,1).equals("a")) {
                System.out.println(str);
            }

            //2.----------
            if(str.charAt(0)=='A' || str.charAt(0)=='a') {
                System.out.println(str);
            }
        }

    }
}
