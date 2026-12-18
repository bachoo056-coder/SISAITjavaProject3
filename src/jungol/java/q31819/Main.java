package jungol.java.q31819;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> jungol = new ArrayList<>(List.of("J", "U", "N", "G", "O", "L"));
        int index = jungol.indexOf(scanner.next());

        System.out.print(index != -1 ? index : "none");
    }
}

//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        String[] arr ={"J","U","N","G","O","L"};
//
//        String C = sc.next();
//
//        boolean eq = false;
//        for(int i=0; i<arr.length; i++) {
//            if(arr[i].equals(C)) {
//                eq = true;
//                System.out.print(i);
//            }
//        }
//        if(eq == false) {
//            System.out.print("none");
//        }
//    }
//}