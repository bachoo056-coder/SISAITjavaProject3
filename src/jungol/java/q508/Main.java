package jungol.java.q508;

public class Main {
    public static void main(String[] args) {
//        System.out.printf("%10s%10s%10s\n","item","count","price");
//        System.out.printf("%10s%10d%10d\n","pen",20,100);
//        System.out.printf("%10s%10d%10d\n","note",5,95);
//        System.out.printf("%10s%10d%10d\n","eraser",110,97);


        String[] ar = {"item","count","price","pen","20","100"};

        for (int i=0; i<ar.length; i++) {
            if(i % 3 == 0 && i != 0) {
                System.out.println();
            }
            System.out.printf("%10s", ar[i]);
        }
    }
}
