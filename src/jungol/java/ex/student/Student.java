package jungol.java.ex.student;

public class Student {
    private int num;
    private String name;

    public Student(int num, String name) {
        this.num = num;
        this.name = name;
    }

    public int getNum() {
        return num;
    }
    public String getName() {
        return name;
    }

    public void print() {
        System.out.println(num + " " + name);
    }
}
