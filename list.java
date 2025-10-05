package Collectionsframeworks;

import java.util.*;

public class list {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("vinodh");
        list.add("Sirisha");
        list.add("Vinisha");
        list.add("Anisha");

        for (String is : list) {
            System.out.println(is);
        }

        System.out.println(list.get(2));
        System.out.println(list.remove("Anisha"));

        System.out.println("*****************");

        // List Linkedlist

        List<String> list2 = new LinkedList<>();
        list2.add("vino");
        list2.add("company");
        list2.add("Product");
        list2.add("base");

        for (String link:list2)
        System.out.println(link);

    }
}
