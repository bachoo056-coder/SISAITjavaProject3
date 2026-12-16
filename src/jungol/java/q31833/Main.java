package jungol.java.q31833;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] values = {sc.nextInt(), sc.nextInt()};
        func(values);
        System.out.println(values[0] + " " + values[1]);
    }

    // func 메서드를 작성하시오.
    static void func(int[] values) {
        if(values[0]<values[1]) {
            values[0] *=2;
            values[1] /=2;
        } else {
            values[0] /=2;
            values[1] *=2;
        }
    }
}
