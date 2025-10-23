package com.marketplace.marketrestapi.controler;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/helloword")
public class HelloWorldController {

    @GetMapping
    public ResponseEntity<String> sayHello(){
        return new ResponseEntity<>("hello alexandr",HttpStatus.OK);
    }



}
