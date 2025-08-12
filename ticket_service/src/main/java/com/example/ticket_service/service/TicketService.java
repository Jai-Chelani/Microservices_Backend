package com.example.ticket_service.service;

import com.example.ticket_service.entity.Ticket;
import com.example.ticket_service.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    public Ticket updateTicket(Long id, Ticket updatedTicket) {
        Optional<Ticket> ticket = ticketRepository.findById(id);
        if(ticket.isPresent()) {
            updatedTicket.setId(id);
            return ticketRepository.save(updatedTicket);
        } else {
            throw new RuntimeException("Ticket Not Found");
        }
    }

    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}

