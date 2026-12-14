package chap4.p54;

public class Main {
    public static void main(String[] args) {
        Integer o1 = new Integer(100);
        Integer o2 = new Integer("200");
        Integer o3 = Integer.valueOf("300");

        int v1 = o1.intValue();
        int v2 = o2.intValue();
        int v3 = o3.intValue();

        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v3);
    }
}
