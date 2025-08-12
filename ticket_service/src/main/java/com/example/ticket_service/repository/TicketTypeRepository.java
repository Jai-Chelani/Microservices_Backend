package com.example.ticket_service.repository;

import com.example.ticket_service.entity.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketTypeRepository extends JpaRepository<TicketType, Long> { }
