
package com.example.buspass.service;

import com.example.buspass.dto.BusDto;
import com.example.buspass.dto.PassengerDto;
import com.example.buspass.entity.Bus;
import com.example.buspass.entity.Passenger;
import com.example.buspass.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    public List<BusDto> getBusDetails() {
        List<Bus> busList = busRepository.findAll();
        List<BusDto> dtoList = new ArrayList<>();
        for (Bus bus : busList) {
            dtoList.add(entityToDto(bus));
        }
        return dtoList;
    }


    public BusDto saveBusDetails(BusDto busDto) {
        Bus bus = convertBusDtoToEntity(busDto);
        Bus savedBus = busRepository.save(bus);
        return entityToDto(savedBus);
    }

    private Bus convertBusDtoToEntity(BusDto busDto) {
        Bus bus = new Bus();
        bus.setBusName(busDto.getBusName());
        bus.setStartPoint(busDto.getStartPoint());
        bus.setEndPoint(busDto.getEndPoint());
        bus.setNumberOfSeats(busDto.getNumberOfSeats());

        if (busDto.getPassengerDtos() != null) {
            List<Passenger> passengerList = new ArrayList<>();
            for (PassengerDto pDto : busDto.getPassengerDtos()) {
                Passenger p = new Passenger();
                p.setPassengerName(pDto.getPassengerName());
                p.setPassengerNumber(pDto.getPassengerNumber());
                p.setPassengerSeatNumber(pDto.getPassengerSeatNumber());
                p.setPassengerGender(pDto.getPassengerGender());
                p.setBus(bus); // important!
                passengerList.add(p);
            }
            bus.setPassengers(passengerList);
        }
        return bus;
    }

    private BusDto entityToDto(Bus bus) {
        BusDto dto = new BusDto();
        dto.setBusId(bus.getBusId());
        dto.setBusName(bus.getBusName());
        dto.setStartPoint(bus.getStartPoint());
        dto.setEndPoint(bus.getEndPoint());
        dto.setNumberOfSeats(bus.getNumberOfSeats());

        if (bus.getPassengers() != null) {
            List<PassengerDto> passengerDtos = new ArrayList<>();
            for (Passenger p : bus.getPassengers()) {
                PassengerDto pDto = new PassengerDto();
                pDto.setPassengerId(p.getPassengerId());
                pDto.setPassengerName(p.getPassengerName());
                pDto.setPassengerNumber(p.getPassengerNumber());
                pDto.setPassengerSeatNumber(p.getPassengerSeatNumber());
                pDto.setPassengerGender(p.getPassengerGender());
                passengerDtos.add(pDto);
            }
            dto.setPassengerDtos(passengerDtos);
        }
        return dto;
    }
}

