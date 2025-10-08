package com.example.buspass.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class PassengerDto {

    private Long passengerId;
    private String passengerName;
    private Long passengerNumber;
    private int passengerSeatNumber;
    private String passengerGender;
    private BusDto busDto;


    public BusDto getBusDto() {
        return busDto;
    }

    public void setBusDto(BusDto busDto) {
        this.busDto = busDto;
    }



    public Long getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Long passengerId) {
        this.passengerId = passengerId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public Long getPassengerNumber() {
        return passengerNumber;
    }

    public void setPassengerNumber(Long passengerNumber) {
        this.passengerNumber = passengerNumber;
    }

    public int getPassengerSeatNumber() {
        return passengerSeatNumber;
    }

    public void setPassengerSeatNumber(int passengerSeatNumber) {
        this.passengerSeatNumber = passengerSeatNumber;
    }

    public String getPassengerGender() {
        return passengerGender;
    }

    public void setPassengerGender(String passengerGender) {
        this.passengerGender = passengerGender;
    }


    }

