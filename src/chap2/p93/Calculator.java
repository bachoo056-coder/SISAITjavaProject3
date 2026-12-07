package chap2.p93;

public class Calculator {
    static double pi = 3.14159;

    static int plus(int x, int y) {
        return x+y;
    }

    static int minus(int x, int y) {
        return x-y;
    }

    public static class CalculatorExample {
        public static void main(String[] args) {
            double result1 = 10*10* pi;
            int result2 = plus(10,5);
            int result3 = minus(10,5);

            System.out.println("result1 : "+result1);
            System.out.println("result2 : "+result2);
            System.out.println("result3 : "+result3);
        }
    }
}
