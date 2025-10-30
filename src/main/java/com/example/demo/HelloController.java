


package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
class HelloController {


    @GetMapping("/hello/{name}")
    public String getMethodName(@PathVariable String name) {
        if("error".equals(name)){

            throw new IllegalArgumentException("this is error");
        }

        return "Hello  :" + name;
    }
    
    
}