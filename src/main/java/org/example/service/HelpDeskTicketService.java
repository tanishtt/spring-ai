package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.HelpDeskTicket;
import org.example.model.TicketRequest;
import org.example.respository.HelpDeskTicketRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HelpDeskTicketService {

    private final HelpDeskTicketRepository helpDeskTicketRepository;

    public HelpDeskTicket createTicket(TicketRequest ticketRequest, String username){
        HelpDeskTicket ticket=HelpDeskTicket.builder()
                .issue(ticketRequest.issue())
                .username(username)
                .status("OPEN")
                .createdAt(Instant.now())
                .eta(Instant.now().plus(7, ChronoUnit.DAYS))
                .build();
        return helpDeskTicketRepository.save(ticket);
    }

    public HelpDeskTicket getTicketById(Long id){
        return helpDeskTicketRepository.findById(id).orElse(null);
    }

    public List<HelpDeskTicket> getTicketsByUsername(String username){
        return helpDeskTicketRepository.findByUsername(username);
    }
    public HelpDeskTicket closeTicket(Long id){
        HelpDeskTicket ticket=helpDeskTicketRepository.findById(id).orElse(null);
        if(ticket!=null){
            ticket.setStatus("CLOSED");
            return helpDeskTicketRepository.save(ticket);
        }
        return null;
    }
}
