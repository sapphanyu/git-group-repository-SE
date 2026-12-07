package com.team.fizzbuzz;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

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

    @Test
    void shouldReturnFizzForMultiplesOfThreeNotFive() {
        assertEquals("Fizz", FizzBuzz.convert(3));
        assertEquals("Fizz", FizzBuzz.convert(6));
        assertEquals("Fizz", FizzBuzz.convert(9));
        assertEquals("Fizz", FizzBuzz.convert(12));
        assertEquals("Fizz", FizzBuzz.convert(99));
    }

    @Test
    void shouldReturnFizzBuzzWhenMultipleOfThreeAndFive() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
        assertEquals("FizzBuzz", FizzBuzz.convert(30));
        assertEquals("FizzBuzz", FizzBuzz.convert(45));
        assertEquals("FizzBuzz", FizzBuzz.convert(60));
        assertEquals("FizzBuzz", FizzBuzz.convert(75));
        assertEquals("FizzBuzz", FizzBuzz.convert(90));
    }

    @Test
    void shouldGenerateResultsFromOneToOneHundred() {
        List<String> results = FizzBuzz.generate1To100();

        assertEquals(100, results.size());
        assertEquals("1", results.get(0));
        assertEquals("2", results.get(1));
        assertEquals("Buzz", results.get(4));
        assertEquals("FizzBuzz", results.get(14));
        assertEquals("FizzBuzz", results.get(29));
        assertEquals("FizzBuzz", results.get(44));
        assertEquals("FizzBuzz", results.get(59));
        assertEquals("FizzBuzz", results.get(74));
        assertEquals("FizzBuzz", results.get(89));
        assertEquals("98", results.get(97));
        assertEquals("Buzz", results.get(99));
    }

    @Test
    void shouldDisplayOneToOneHundredInMain() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        try {
            FizzBuzz.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String[] items = outputStream.toString().trim().split(", ");
        assertEquals(100, items.length);
        assertEquals("1", items[0]);
        assertEquals("FizzBuzz", items[14]);
        assertEquals("Buzz", items[99]);
    }
}
