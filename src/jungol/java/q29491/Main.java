package jungol.java.q29491;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String S = sc.next();

//        if(S.indexOf("@") == 0 || S.indexOf("@") == S.length()-1) {
//            System.out.print("NO");
//        } else if (S.indexOf("@") == -1) {
//            System.out.print("NO");
//        } else {
//            System.out.print("YES");
//        }
        boolean bl = false;
         for(int i=1; i<S.length()-1; i++) {
             if(S.charAt(i) == '@') {
                 bl = true;
             }
         }
         if(bl == false) {
             System.out.println("NO");
         } else {
             System.out.println("YES");
         }
    }
}
