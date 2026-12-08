package chap3.p32;

public class KumhoTire extends Tire {
    public KumhoTire(String location, int maxRotation) {
        super(location,maxRotation);
    }

    public boolean roll() {
        ++accumulatedRotation;
        if(accumulatedRotation<maxRotation) {
            System.out.println(location+"KumhokTire 수명: "+(maxRotation-accumulatedRotation)+"회");
            return true;
        } else {
            System.out.println("***"+location+"KumhokTire 펑크 ***");
            return false;
        }
    }
}
