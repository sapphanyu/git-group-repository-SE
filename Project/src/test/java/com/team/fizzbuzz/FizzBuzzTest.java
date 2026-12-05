package com.team.fizzbuzz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {

    @Test
    void shouldReturnBuzzWhenMultipleOfFive() {
        assertEquals("Buzz", FizzBuzz.convert(5));
        assertEquals("Buzz", FizzBuzz.convert(10));
        assertEquals("Buzz", FizzBuzz.convert(20));
        assertEquals("Buzz", FizzBuzz.convert(25));
        assertEquals("Buzz", FizzBuzz.convert(50));
        assertEquals("Buzz", FizzBuzz.convert(100));
    }

    @Test
    void shouldReturnNumberAsStringWhenNotMultipleOfThreeOrFive() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("2", FizzBuzz.convert(2));
        assertEquals("4", FizzBuzz.convert(4));
        assertEquals("7", FizzBuzz.convert(7));
        assertEquals("98", FizzBuzz.convert(98));
    }
    void shouldReturnFizzForMultiplesOfThreeNotFive() {
        assertEquals("Fizz", FizzBuzz.convert(3));
        assertEquals("Fizz", FizzBuzz.convert(6));
        assertEquals("Fizz", FizzBuzz.convert(9));
        assertEquals("Fizz", FizzBuzz.convert(12));
        assertEquals("Fizz", FizzBuzz.convert(99));
    }
}