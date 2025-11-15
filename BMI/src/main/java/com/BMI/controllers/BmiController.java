package com.BMI.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BMI.DTOs.UserRequestDto;
import com.BMI.DTOs.UserResponseDto;
import com.BMI.services.BmiService;

@RestController
@RequestMapping("/api")
public class BmiController {

    @Autowired
    private BmiService bmiService;

    @GetMapping("/getbmi")
    public ResponseEntity<UserResponseDto> calculatebmis(@RequestBody UserRequestDto userRequestDto) {
        UserResponseDto response = bmiService.calculateBmi(userRequestDto);
        return ResponseEntity.ok(response);
    }
}
