package chap2.p65;

public class RunningAnimal {
    public static void main(String[] args) {
        Animal ani1 = new Animal();
        ani1.setName("Cat");
        ani1.age = 10;

        System.out.println(ani1.getName());
        System.out.println(ani1.age);
    }
}
