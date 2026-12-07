package com.team.fizzbuzz;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    public static String convert(int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        }
        if (number % 3 == 0) {
            return "Fizz";
        }
        if (number % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(number);
    }

    public static List<String> generate1To100() {
        List<String> results = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            results.add(convert(i));
        }
        return results;
    }

    public static void main(String[] args) {
        System.out.println(String.join(", ", generate1To100()));
    }
}
