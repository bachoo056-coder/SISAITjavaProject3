package jungol.java.ex.student;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        for (int i=0; i<3; i++) {
//            int num = sc.nextInt();
//            String name = sc.next();
//            Student student = new Student(num, name);
//            System.out.print("클래쓰 : ("+student.getNum() + ", " + student.getName()+")");
//        }
        Student[] stu = new Student[3];
        for(int i=0; i< stu.length; i++) {
            int num = sc.nextInt();
            String name = sc.next();

            stu[i] = new Student(num, name);
        }

        for(int i=0; i<stu.length; i++) {
            stu[i].print();
        }
    }
}
