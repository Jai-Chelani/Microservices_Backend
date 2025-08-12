package com.example.ticket_service.repository;

import com.example.ticket_service.entity.TicketLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketLogRepository extends JpaRepository<TicketLog, Long> { }
