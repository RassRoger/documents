package com.roger.interviews.utils;

public class Utils {

    public static boolean stringContainsVowels(String word){
        return word.toLowerCase().matches(".*[aeiou].*");
    }
}
