package chap5.p59;

import java.util.Iterator;
import java.util.TreeSet;

public class ComparableExample {
    public static void main(String[] args) {
        TreeSet<Person> treeSet = new TreeSet<Person>();

        treeSet.add(new Person("홍길동", 45));
        treeSet.add(new Person("김자바", 25));
        treeSet.add(new Person("박지원", 31));

        Iterator<Person> interator = treeSet.iterator();
        while(interator.hasNext()) {
            Person person = interator.next();
            System.out.println(person.name + ":" + person.age);
        }
    }
}
