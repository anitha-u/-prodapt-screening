package com.example.demo.controller;

import org.apache.commons.lang3.StringUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    @GetMapping("/remove")
    public ResponseEntity<String> removeFirstAndLastCharacter(@RequestParam("originalString") String originalString) {
        if (StringUtils.isEmpty(originalString) || originalString.length() < 2) {
            return ResponseEntity.badRequest().body("String length must be 2 character");
        }
        if(originalString.length()==2){
            return ResponseEntity.ok("");
        }
        String modifiedString = originalString.substring(1, originalString.length()-1);
        return ResponseEntity.ok(modifiedString);
    }
}
