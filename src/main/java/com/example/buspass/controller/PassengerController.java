package com.example.buspass.controller;

import com.example.buspass.dto.PassengerDto;
import com.example.buspass.service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passengers")
public class PassengerController {

    @Autowired
    private PassengerService passengerService;

    @GetMapping
    public List<PassengerDto> getAllPassengers() {
        return passengerService.getPassengerDetails();
    }
}
