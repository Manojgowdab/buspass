package com.example.buspass.controller;

import com.example.buspass.dto.BusDto;
import com.example.buspass.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/buses")
public class BusController {

    @Autowired
    private BusService busService;

    @GetMapping
    public List<BusDto> getBusDetails() {
        return busService.getBusDetails();
    }

    @PostMapping
    public String saveBusDetails(@RequestBody BusDto busDto) {
        busService.saveBusDetails(busDto);
        return "successfully returned "+ busDto.getBusName();

    }
}
