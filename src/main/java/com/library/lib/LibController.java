package com.library.lib;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibController {   

    @Autowired
    private LibService libService;

    @GetMapping("/hello")
    public String hello() {
        return libService.getHelloMessage();
    }
}