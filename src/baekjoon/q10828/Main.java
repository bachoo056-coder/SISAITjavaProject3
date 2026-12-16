package baekjoon.q10828;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stk = new Stack<Integer>();

        int N = sc.nextInt();
        for (int t = 0; t < N; t++) {
            String cmd = sc.next();

            switch (cmd) {
                case "push":
                    int i = sc.nextInt();
                    stk.push(i);
                    break;
                case "pop":
                    try {
                        System.out.println(stk.pop());
                    } catch (Exception e) {
                        System.out.println(-1);
                    }
                    break;
                case "size":
                    System.out.println(stk.size());
                    break;
                case "empty":
                    if (stk.isEmpty()) {
                        System.out.println(1);
                    } else {
                        System.out.println(0);
                    }
                    break;
                case "top":
                    try {
                        System.out.println(stk.peek());
                    } catch (Exception e) {
                        System.out.println(-1);
                    }
                    break;
            }
        }
    }
}
