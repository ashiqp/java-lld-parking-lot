package com.palakkal.parkinglot.strategies.spotassignmentstrategy;

import com.palakkal.parkinglot.models.*;

public interface SpotAssignmentStrategy {
    ParkingSpot assignSpot(ParkingLot parkingLot,
                           SpotType spotType,
                           EntryGate entryGate);
}
