package com.ticketing.service;

import com.ticketing.model.Ticket;
import com.ticketing.model.User;
import com.ticketing.repository.TicketRepository;
import com.ticketing.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository   userRepository;

    public TicketService(TicketRepository ticketRepository,
                         UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository   = userRepository;
    }

    public Ticket createTicket(String title, String description, String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Ticket ticket = new Ticket();
        ticket.setTitle(title);
        ticket.setDescription(description);
        ticket.setCreatedByUserId(userId);
        ticket.setCreatedByName(user.getName());
        ticket.setCreatedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Ticket> getMyTickets(String userId) {
        return ticketRepository.findByCreatedByUserId(userId);
    }

    public Ticket resolveTicket(String ticketId, String adminId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        if (ticket.getStatus() == Ticket.Status.RESOLVED) {
            throw new RuntimeException("Ticket is already resolved");
        }

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        ticket.setStatus(Ticket.Status.RESOLVED);
        ticket.setResolvedByAdminId(adminId);
        ticket.setResolvedByName(admin.getName());
        ticket.setResolvedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }
}
