package chap1.p59;

public class BiteNoExample {
    public static void main(String[] args) {
        int a = 10;
        int b = ~a;

        System.out.println(a);
        System.out.println(b);
        System.out.println(~b);
        System.out.println(Integer.toBinaryString(a));
        System.out.println(Integer.toBinaryString(b));
    }
}
