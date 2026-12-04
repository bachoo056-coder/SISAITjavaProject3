package chap2.p74.sedanFactory;

import chap2.p74.component.Tire;

public class Sedan {
    public static void main(String[] args) {
        //chap2.p74.component.Tire compoTire = new chap2.p74.component.Tire();
        Tire compoTire = new Tire();
        compoTire.setSize(20);

        System.out.println(compoTire.getSize());
    }
}
