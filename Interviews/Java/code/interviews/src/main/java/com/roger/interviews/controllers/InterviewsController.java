package com.roger.interviews.controllers;

import com.roger.interviews.models.Fibonacci;
import com.roger.interviews.services.InterviewServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class InterviewsController {

    InterviewServices service;

    @Autowired
    InterviewsController(InterviewServices service){
        this.service = service;
    }

    @GetMapping("/hello")
    public String hello(@RequestParam Optional<String> queryString){
        return "Hello World!!! " +  queryString.orElseGet(() -> "queryString not provided!!");
    }


    @GetMapping(value = {"/pathVariable", "/pathVariable/{pathVariable}"})
    public ResponseEntity<String> pathVariable(@PathVariable Optional<String> pathVariable) {
        String text = "";
        if(pathVariable.isPresent()){
            text = "path Variable is present " + pathVariable;
        }else {
            text = "we don't received path variable";
        }
        return new ResponseEntity<>(text, HttpStatus.OK);
    }

    @GetMapping("/vowels")
    public ResponseEntity<String> vowels(@RequestParam Optional<String> word){
        String text = "";
        if(word.isPresent()){
            text = service.containsVowels(word.get());
        }else {
            text = "word not provided!!";
        }
        return new ResponseEntity<>(text, HttpStatus.OK);
    }

    @GetMapping("/fibonacci")
    public ResponseEntity<Fibonacci> fibonacci(@RequestParam Optional<String> sequence){
        Fibonacci fibObj = null;
        if(sequence.isPresent()){
            int seq;
            try {
                seq = Integer.parseInt(sequence.get());
                fibObj = service.fibonacci(seq);
            } catch(Exception ex) {
                return new ResponseEntity<>(
                        new Fibonacci("", null, "", ex.getMessage()), HttpStatus.OK);
            }
        }else {
            fibObj = new Fibonacci("", null, "", "sequence not provided!!");
        }
        return new ResponseEntity<>(fibObj, HttpStatus.OK);
    }

    @GetMapping("/countCharacters")
    public ResponseEntity<Map<String, Long>> countCharacters(@RequestParam Optional<String> word){
        Map<String, Long> map = null;
        if(word.isPresent()){
            map = service.countCharacters(word.get());
        }else {
            map = new HashMap<>();
            map.put("word not provided!!", 0L);
        }
        return new ResponseEntity<>(map, HttpStatus.OK);
    }

}
