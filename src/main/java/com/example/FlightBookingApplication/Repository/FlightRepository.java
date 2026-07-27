package com.example.FlightBookingApplication.Repository;

import com.example.FlightBookingApplication.Database.FlightList;
import com.example.FlightBookingApplication.Entity.Flight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FlightRepository {
    @Autowired
    FlightList flightList;
    public List<Flight> getAllLists(){
        return flightList.getAllFlights();
    }
}
