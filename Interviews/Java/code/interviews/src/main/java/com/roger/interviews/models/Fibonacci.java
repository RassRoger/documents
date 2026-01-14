package com.roger.interviews.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record Fibonacci(
    String sequence,
    List<Integer> lstNum,
    String fibonacci,
    String error
) {}
