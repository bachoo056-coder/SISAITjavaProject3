package jungol.java.q153;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] num = new int[100];
        int c = 0;

        for(int i=0; i<num.length; i++) {
            num[i] = sc.nextInt();
            c++;
            if(num[i] == -1 ) {
                break;
            }
        }

        for(int i=4; i>1; i--) {
            if((c-i)>=0) {
                System.out.print(num[c-i] + " ");
            }
        }
    }
}
