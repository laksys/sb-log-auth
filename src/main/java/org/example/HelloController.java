package org.example;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api")
public class HelloController {
  @GetMapping
  public String sayHello(){
    return "hello, welcome to public page!";
  }
  @GetMapping("/admin")
  public String helloAdmin(){
    return "hello, ADMIN welcome!";
  }
  @GetMapping("/user")
  public String helloUser(){
    return "hello, USER welcome!";
  }
}
