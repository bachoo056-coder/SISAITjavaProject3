package chap4.p44;

public class Main {
    public static void main(String[] args) {
        String data = "ABC";
        System.out.println(data);
        System.out.println(data.hashCode());

        data += "DEF";
        System.out.println(data);
        System.out.println(data.hashCode());
    }
}
