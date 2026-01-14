package com.roger.interviews.services;

import com.roger.interviews.models.Fibonacci;
import com.roger.interviews.utils.Utils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class InterviewServices {

    public String containsVowels(String word) {
        return Utils.stringContainsVowels(word) ? "The word contains vowels" : "It does not contains vowels";
    }

    public Fibonacci fibonacci(int sequence){
        List<Integer> lstNum = new ArrayList<>();
        for (int i = 0; i < sequence; i++) {
            lstNum.add(fibonacciRecursive(i));
        }
        String fib = lstNum.stream()
                .map((Integer i) -> Integer.toString((int) i))
                .collect(Collectors.joining(" "));
        return new Fibonacci(String.valueOf(sequence), lstNum, fib, "");
    }

    private int fibonacciRecursive(int number){
        if (number <= 1)
            return number;
        return fibonacciRecursive(number - 1) + fibonacciRecursive(number - 2);
    }

    public Map<String, Long> countCharacters(String word){
        List<String> lstChar = Arrays.stream(word.toLowerCase().split("")).toList();
        return lstChar.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }
}
