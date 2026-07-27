package com.example.FlightBookingApplication.Database;

import com.example.FlightBookingApplication.Entity.Flight;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class SimpleFlightList implements FlightList{
    List<Flight> listOfFlight = new ArrayList<>();

    public SimpleFlightList() {
        listOfFlight.add(new Flight("FLOO1","LA","STOCKHOLM"));
        listOfFlight.add(new Flight("FLOO2","LA","STOCKHOLM"));
        listOfFlight.add(new Flight("FLOO3","LA","TEXAS"));
        listOfFlight.add(new Flight("FLOO4","Del","Bom"));
        listOfFlight.add(new Flight("FLOO5","London","PARIS"));
        listOfFlight.add(new Flight("FLOO6","LA","NEW YORK"));
        listOfFlight.add(new Flight("FLOO8","DELHI","VIENNA"));
        listOfFlight.add(new Flight("FLOO9","MUMBAI","BANGLORE"));
        listOfFlight.add(new Flight("FLO11","NOIDA","LUCKNOW"));
        listOfFlight.add(new Flight("FLO12","KOCHI","PRAYAGRAJ"));
        listOfFlight.add(new Flight("FLO10","NOIDA","MUMBAI"));
    }

    @Override
    public List<Flight> getAllFlights() {
        return this.listOfFlight;
    }
}
