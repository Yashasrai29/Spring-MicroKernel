package org.example.demo.impl;

import org.example.demo.service.Vehicle;
import org.springframework.stereotype.Component;

@Component
public class VehicleFactory {

    public static Vehicle getVehicle(){
        return new VehicleImpl();
    }
}
