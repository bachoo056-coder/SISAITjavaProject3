package chap2.p82;

public class Car {
    String color;
    int cc;

    Car() {

    }

    Car(String color, int cc) {
        this.color = color;
        this.cc = cc;
    }

    public static void main(String[] args) {
        Car myCar1 = new Car();
        Car myCar2 = new Car("black", 3000);

        System.out.println(myCar1.color);
        System.out.println(myCar1.cc);
        System.out.println(myCar2.color);
        System.out.println(myCar2.cc);
    }
}
