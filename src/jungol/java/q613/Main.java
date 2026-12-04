package jungol.java.q613;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.next();
        String school = sc.next();
        int grade = sc.nextInt();

        Student stu1 = new Student();
        stu1.setName(name);
        System.out.println("Name : "+stu1.getName());

        Student stu2 = new Student();
        stu2.setSchool(school);
        System.out.println("School : "+stu2.getSchool());

        Student stu3 = new Student();
        stu2.setGrade(grade);
        System.out.println("Grade : "+stu2.getGrade());

    }
}

class Student {
    private String name;
    private String school;
    private int grade;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getSchool() {
        return school;
    }
    public void setSchool(String school) {
        this.school = school;
    }

    public int getGrade() {
        return grade;
    }
    public void setGrade(int grade) {
        this.grade = grade;
    }
}
