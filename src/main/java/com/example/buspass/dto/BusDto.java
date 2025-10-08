package com.example.buspass.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class BusDto {

    private Long busId;
    private String busName;
    private String startPoint;
    private String endPoint;
    private int numberOfSeats;
    private List<PassengerDto> passengerDtos;

    public Long getBusId() {
        return busId;
    }

    public void setBusId(Long busId) {
        this.busId = busId;
    }

    public String getBusName() {
        return busName;
    }

    public void setBusName(String busName) {
        this.busName = busName;
    }

    public String getStartPoint() {
        return startPoint;
    }

    public void setStartPoint(String startPoint) {
        this.startPoint = startPoint;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(String endPoint) {
        this.endPoint = endPoint;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }


    public List<PassengerDto> getPassengerDtos() {
        return passengerDtos;
    }

    public void setPassengerDtos(List<PassengerDto> passengerDtos) {
        this.passengerDtos = passengerDtos;
    }
}
