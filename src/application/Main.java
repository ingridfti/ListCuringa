package application;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> myInts = Arrays.asList(5, 2, 10);
        printList(myInts);

        List<String> myStrings = Arrays.asList("Marcia", "Breno", "Cauã");
        printList(myStrings);
    }

    public static void printList(List<?> list) {
        // list.add(3); (nao pode adicionar el lista curinga1)
        for (Object obj : list) {
            System.out.println(obj);
        }
    }
}