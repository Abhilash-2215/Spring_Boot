package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/api")

public class StudentController {
   @PostMapping("/students/{name}")
   public String student(@PathVariable String name)
   {
        return name;
   }
   @GetMapping("/students/{name}")
   public String print(@PathVariable String name)
   {
        return "abhi";
   }

   @GetMapping("/students/{id}")
   public int ids(@PathVariable int id)
   {
    return id;
   }
   @PutMapping("/students/{id}")
   public int ids1(@PathVariable int id)
   {
    return id;
    
    }
   @DeleteMapping("/students/{id1}")
   public int ids2(@PathVariable int id1)
   {
        return id1;
        
    }

   
    
}
