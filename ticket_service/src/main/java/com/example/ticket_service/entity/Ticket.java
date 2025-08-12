package com.example.ticket_service.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@Table(name = "ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestor;
    private LocalDate changeStartDate;
    private LocalDate changeEndDate;
    private LocalTime startTime;
    private LocalTime endTime;

    @Lob
    private String assetDetails; // Could store JSON as String

    @ManyToOne
    @JoinColumn(name = "ticket_type_id")
    private TicketType ticketType;

    @Lob
    private String changeInstructions;

    public void setId(Long id) {
    }
}
