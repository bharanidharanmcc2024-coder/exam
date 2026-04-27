package com.library.lib;

import org.springframework.stereotype.Service;

@Service
public class LibService {
    
    public String getHelloMessage() {
        return "Hello from LibService!";
    }
}
