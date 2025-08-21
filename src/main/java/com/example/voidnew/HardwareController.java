package com.example.voidnew;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HardwareController {

    private final CheckingComponents checkingComponents;

    @Autowired
    public HardwareController(CheckingComponents checkingComponents) {
        this.checkingComponents = checkingComponents;
    }

    @GetMapping("/hardware")
    public String getHardwareInfo() {
        return checkingComponents.checkHardware();
    }
}