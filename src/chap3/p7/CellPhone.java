package chap3.p7;

public class CellPhone {
    String model;
    String color;

    void powerOn() {
        System.out.println("power on");
    }

    void powerOff() {
        System.out.println("power off");
    }

    void bell() {
        System.out.println("bell ring");
    }

    void sendVoice(String message) {
        System.out.println("send message : "+message);
    }

    void receiveVoice(String message) {
        System.out.println("receivev message : "+message);
    }

    void hangUp() {
        System.out.println("hang up");
    }
}
