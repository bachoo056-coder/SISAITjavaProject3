package jungol.java.q29483;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        String s = sc.next();
//
//        if(s.length()>5) {
//            System.out.print("LONG");
//        } else {
//            System.out.print("SHORT");
//        }

        System.out.print(sc.next().length() > 5 ? "LONG" : "SHORT");
    }
}
