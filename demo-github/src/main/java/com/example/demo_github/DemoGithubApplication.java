package com.example.demo_github;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class DemoGithubApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoGithubApplication.class, args);
    }
<<<<<<< HEAD
=======
}

@RestController
class HelloWorldController {
    @GetMapping("/")
    public String sayHello() {
        return "Hello, World!";
    }
>>>>>>> c5afe2faf7b288eb2d923e07735d03178018fe5e
}

@RestController
class HelloWorldController {
    @GetMapping("/")
    public String sayHello() {
        return "Hello, World!";
    }
}