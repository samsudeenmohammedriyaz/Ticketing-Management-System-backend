package com.ticketing.controller;

import com.ticketing.model.Ticket;
import com.ticketing.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ResponseEntity<?> createTicket(@RequestBody Map<String, String> body,
                                          Authentication auth) {
        try {
            String userId = (String) auth.getCredentials();
            Ticket ticket = ticketService.createTicket(
                body.get("title"),
                body.get("description"),
                userId
            );
            return ResponseEntity.ok(ticket);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<Ticket>> getTickets(Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {
            return ResponseEntity.ok(ticketService.getAllTickets());
        } else {
            String userId = (String) auth.getCredentials();
            return ResponseEntity.ok(ticketService.getMyTickets(userId));
        }
    }

    @PatchMapping("/{id}/resolve")
    public ResponseEntity<?> resolveTicket(@PathVariable String id,
                                           Authentication auth) {
        try {
            String adminId = (String) auth.getCredentials();
            Ticket resolved = ticketService.resolveTicket(id, adminId);
            return ResponseEntity.ok(resolved);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
