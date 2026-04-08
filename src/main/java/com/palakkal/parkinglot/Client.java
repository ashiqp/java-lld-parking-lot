package com.palakkal.parkinglot;

import com.palakkal.parkinglot.controllers.ParkingLotController;
import com.palakkal.parkinglot.controllers.TicketController;
import com.palakkal.parkinglot.dtos.*;
import com.palakkal.parkinglot.repositories.ParkingLotRepository;
import com.palakkal.parkinglot.repositories.TicketRepository;
import com.palakkal.parkinglot.services.ParkingLotService;
import com.palakkal.parkinglot.services.TicketService;
import com.palakkal.parkinglot.strategies.spotassignmentstrategy.RandomSpotAssignmentStrategy;
import com.palakkal.parkinglot.strategies.spotassignmentstrategy.SpotAssignmentStrategy;

public class Client {

    public static void main(String[] args) {
        ObjectRegistry.put("parkingLotRepository", new ParkingLotRepository());
        ObjectRegistry.put("parkingLotService", new ParkingLotService(
                (ParkingLotRepository) ObjectRegistry.get("parkingLotRepository")
        ));
        ObjectRegistry.put("parkingLotController", new ParkingLotController(
                (ParkingLotService) ObjectRegistry.get("parkingLotService")
        ));
        ObjectRegistry.put("ticketRepository", new TicketRepository());
        ObjectRegistry.put("spotAssignmentStrategy", new RandomSpotAssignmentStrategy());
        ObjectRegistry.put("ticketService", new TicketService(
                (TicketRepository) ObjectRegistry.get("ticketRepository"),
                (SpotAssignmentStrategy) ObjectRegistry.get("spotAssignmentStrategy"),
                (ParkingLotRepository) ObjectRegistry.get("parkingLotRepository")
        ));
        ObjectRegistry.put("ticketController", new TicketController(
                (TicketService) ObjectRegistry.get("ticketService")
        ));


        ParkingLotController parkingLotController = (ParkingLotController) ObjectRegistry.get("parkingLotController");
        CreateParkingLotRequestDto request = new CreateParkingLotRequestDto();
        request.setAddress("Delhi Airport");
        request.setNumberOfFloors(4);

        CreateParkingLotResponseDto response =
                parkingLotController.createParkingLot(request);

        if (response.getResponseStatus().equals(ResponseStatusDto.FAILURE)) {
            System.out.println("Something is wrong");
        } else {
            System.out.println(response.getParkingLot());
        }

        UpdateParkingLotRequestDto updateParkingLotRequest = new UpdateParkingLotRequestDto();
        updateParkingLotRequest.setParkingLotId(1L);
        updateParkingLotRequest.setAddress("Noida");

        UpdateParkingLotResponseDto responseDto = parkingLotController.updateAddress(updateParkingLotRequest);

        System.out.println(responseDto);
    }
}