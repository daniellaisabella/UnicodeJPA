package org.example.unicodejpa.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UnicodeRestController {

    @GetMapping("/unicode/{i}")
    public String unicodeToChar(@PathVariable int i){
        char c = (char)i;
        return "unicode=" + i + ", char=" +c;
    }

    @GetMapping("/char/{c}")
    public String unicodeToChar(@PathVariable char c){
        int i = c;
        return "char=" + c + ", unicode=" +i;
    }




}
