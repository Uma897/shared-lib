package com.amazon.practice.sharedlib;

public class StringUtils {
    public static String shout(String input) {
        return input == null ? "" : input.toUpperCase() + "!";
    }
}
