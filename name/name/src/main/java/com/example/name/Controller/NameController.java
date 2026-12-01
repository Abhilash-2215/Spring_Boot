package com.example.name.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class NameController {
    @PutMapping("/name")
    public String calling()
    {
        return "Abhi";
    }
    @PostMapping("/leapyear")
    public int leapyear()
    {
        return 2028;
    }
    
}
