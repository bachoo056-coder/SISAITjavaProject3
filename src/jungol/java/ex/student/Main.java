package jungol.java.ex.student;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i=0; i<3; i++) {
            int num = sc.nextInt();
            String name = sc.next();
            Student student = new Student(num, name);
            System.out.print(student.getNum() + ", " + student.getName());
        }
    }
}
