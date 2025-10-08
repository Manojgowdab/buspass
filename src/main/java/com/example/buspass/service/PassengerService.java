package com.example.buspass.service;


import com.example.buspass.dto.BusDto;
import com.example.buspass.dto.PassengerDto;
import com.example.buspass.entity.Bus;
import com.example.buspass.entity.Passenger;
import com.example.buspass.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PassengerService {

    @Autowired
    private PassengerRepository passengerRepository;

    public List<PassengerDto> getPassengerDetails() {
        List<Passenger> passengers = passengerRepository.findAll();
        List<PassengerDto> passengerDtos = new ArrayList<>();

        for (Passenger p : passengers) {
            PassengerDto dto = new PassengerDto();
            dto.setPassengerId(p.getPassengerId());
            dto.setPassengerName(p.getPassengerName());
            dto.setPassengerNumber(p.getPassengerNumber());
            dto.setPassengerSeatNumber(p.getPassengerSeatNumber());
            dto.setPassengerGender(p.getPassengerGender());

            if (p.getBus() != null) {
                Bus bus = p.getBus();
                BusDto busDto = new BusDto();
                busDto.setBusId(bus.getBusId());
                busDto.setBusName(bus.getBusName());
                busDto.setStartPoint(bus.getStartPoint());
                busDto.setEndPoint(bus.getEndPoint());
                busDto.setNumberOfSeats(bus.getNumberOfSeats());
                dto.setBusDto(busDto);
            }
            passengerDtos.add(dto);
        }
        return passengerDtos;
    }


}