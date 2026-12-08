package jungol.java.q31786;

import java.util.Scanner;

class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        Point[] point = new Point[t];

        for(int test=0; test<t; test++) {
            int x =sc.nextInt();
            int y = sc.nextInt();
            Point p = new Point(x, y);
            point[test] = p;
//            System.out.println(point.getX()+" "+point.getY());
        }
        for(int test=0; test<point.length; test++) {

        }
    }
}