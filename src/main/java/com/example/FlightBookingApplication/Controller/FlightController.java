package com.example.FlightBookingApplication.Controller;

import com.example.FlightBookingApplication.Entity.Flight;
import com.example.FlightBookingApplication.Service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;
@Controller
public class FlightController {
    @Autowired
    FlightService flightService;
    @RequestMapping
    public String searchFlight(){
        return "search";
    }
    @RequestMapping(value = "/flightsearchresult",method = RequestMethod.POST)
    public String getFlightResult(@RequestParam("source") String source, @RequestParam("destination") String destination, Model model){
        List<Flight> listOfFlight = flightService.getAllFlightsFromSourceToDestination(source, destination);
        model.addAttribute("listofsearchedflightes",listOfFlight);
        return "success";
    }

}
