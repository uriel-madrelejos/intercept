package com.example.interceptor_api;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@org.springframework.stereotype.Controller
@RequestMapping(value = "intercept")
@Slf4j
public class Controller {


    @GetMapping
    public ResponseEntity<String> sample(){
        System.out.println("Inside Controller");
        return new ResponseEntity<>(HttpStatus.ACCEPTED);

    }
}
