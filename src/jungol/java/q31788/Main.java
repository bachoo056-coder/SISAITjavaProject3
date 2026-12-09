package jungol.java.q31788;

import java.util.Scanner;

class Member {
    private String name;
    private int age;
    private boolean active;

    public Member(String name, int age, boolean active) {
        this.name = name;
        this.age = age;
        this.active = active;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isActive() {
        return active;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for(int i=0; i<T; i++) {
            String name = sc.next();
            int age = sc.nextInt();
            boolean active = sc.nextBoolean();
            Member member = new Member(name, age, active);
            System.out.println(member.getName() + " " + member.getAge() + " " + member.isActive());
        }
    }
}