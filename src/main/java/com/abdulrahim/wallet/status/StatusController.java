package com.abdulrahim.wallet.status;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class StatusController {

    @GetMapping("/status")
    public String status(){
        return "Wallet service is running";
    }
}




