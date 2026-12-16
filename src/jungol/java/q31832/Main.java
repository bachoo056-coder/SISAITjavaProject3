package jungol.java.q31832;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        String op = sc.next();
        int b = sc.nextInt();

        System.out.printf("%d %s %d = %.0f",a,op,b,(double) calculate(a, op, b));
    }

    static int calculate(int a, String op, int b) {
//            if(op.equals("+")) {
//                return a+b;
//        } else if (op.equals("-")) {
//                return a-b;
//            } else if(op.equals("*")) {
//                return  a*b;
//            } else if(op.equals("/")) {
//                return a/b;
//        } else {
//                return 0;
//            }
        return op.equals("+") ? a+b : op.equals("-") ? a-b : op.equals("*") ? a*b : op.equals("/") ? a/b : 0;
    }
}
