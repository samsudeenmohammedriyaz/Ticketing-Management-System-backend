package com.ticketing.repository;

import com.ticketing.model.Ticket;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TicketRepository extends MongoRepository<Ticket, String> {
    List<Ticket> findByCreatedByUserId(String userId);
    List<Ticket> findByStatus(Ticket.Status status);
    List<Ticket> findAllByOrderByCreatedAtDesc();
}
