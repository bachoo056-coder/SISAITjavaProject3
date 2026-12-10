package jungol.java.q1523;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        if(n<=100 && m>0 && m<=3) {
            switch (m) {
                case 1 :
                    for(int i=0; i<n; i++) {
                        for(int j=0; j<=i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    } break;


                case 2 :
                    for(int i=n; i>0; i--) {
                        for(int j=0; j<i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;


                case 3 :
                    for(int i=0; i<n; i++) {
                        for(int j=0; j<n-i-1; j++) {
                            System.out.print(" ");
                        }

                        //1.------------------
//                        for(int j=0; j<=i; j++) {
//                            System.out.print("*");
//                        }
//
//                        for(int j=0; j<i; j++) {
//                            System.out.print("*");
//                        }
//
//                        for(int j=0; j<n-i-1; j++) {
//                            System.out.print(" ");
//                        }

                        //2.---------------------
                        for(int j=0; j<2*i+1; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;
            }
        } else {
            System.out.print("INPUT ERROR!");
        }
    }
}