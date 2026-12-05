package com.team.fizzbuzz;

public class FizzBuzz {

    public static String convert(int number) {
        if (number % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(number);
    }
}