package com.example.ticket_system.controller;

import com.example.ticket_system.entity.Ticket;
import com.example.ticket_system.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor

public class TicketController {

    private final TicketService ticketService;

    @GetMapping
    public List<Ticket> getTickets() {
        return ticketService.getAllTickets();
    }

    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {
        return ticketService.saveTicket(ticket);
    }

    @GetMapping("/status/{status}")
    public List<Ticket> getByStatus(@PathVariable String status) {
        return ticketService.getByStatus(status);
    }
}