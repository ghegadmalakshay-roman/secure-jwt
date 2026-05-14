package com.mindcraft.secure;



import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/test")
    public String test() {

        return "Protected API Accessed";
    }
    
    @GetMapping("/test1")
    public String test1() {

        return "Protected API Accessed test1 ";
    }
}