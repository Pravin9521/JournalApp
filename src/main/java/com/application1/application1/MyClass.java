package com.application1.application1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyClass {

       @Autowired
       private Dog dog;

       @GetMapping("hello")
       public String sayHello(){
           return "Hello Pravin";
       }

       @GetMapping("dog")
       public String sound(){
           return dog.bark();
       }

}
