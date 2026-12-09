package jungol.java.q31787;

import java.util.Scanner;

class Player {
    private String name;
    private int level;
    private int health;

    public Player(String name, int level, int health) {
        this.name = name;
        this.level = level;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }

    public void print() {
        System.out.println(name + " " + level + " " + health);
    }
}

    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int T = sc.nextInt();
//
//            for (int i = 0; i < T; i++) {
//                String name = sc.next();
//                int level = sc.nextInt();
//                int health = sc.nextInt();
//                Player player = new Player(name, level, health);
//            }

            Player[] P = new Player[T];
            for(int i=0; i<P.length; i++) {
                String name = sc.next();
                int level = sc.nextInt();
                int health = sc.nextInt();

                P[i] = new Player(name, level, health);
            }

            for(int i=0; i<P.length; i++) {
                P[i].print();
            }
        }
    }