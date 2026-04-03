package com.palakkal.parkinglot.controllers;

import com.palakkal.parkinglot.dtos.GenerateTicketRequestDto;
import com.palakkal.parkinglot.dtos.GenerateTicketResponseDto;
import com.palakkal.parkinglot.services.TicketService;

public class TicketController {
    private TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public GenerateTicketResponseDto generateTicket(
            GenerateTicketRequestDto request
    ) {
        return null;
    }
}
