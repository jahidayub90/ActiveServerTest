package com.active.server.test.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ActiveHeartBeatController {

    @GetMapping("/health1")
    public ResponseEntity<String> health(){   //throws InterruptedException
        //Thread.sleep(15000);
        // return ResponseEntity.ok("UP"); // for up test
        return ResponseEntity.status(503).body("DOWN"); // for down Test
    }


}

