package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class App {
    public String getGreeting() {
        return "Hello World!";
    }

    public static <T> ArrayList<T> removeDuplicates(ArrayList<T> list) {
        ArrayList<T> result = new ArrayList<>();
        Set<T> seen = new HashSet<>();

        for (T item : list) {
            if (!seen.contains(item)) {
                seen.add(item);   
                result.add(item);  
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(new App().getGreeting());

        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(1);
        nums.add(3);
        nums.add(3);
        nums.add(5);
        nums.add(5);

        System.out.println(removeDuplicates(nums)); 
    }
}