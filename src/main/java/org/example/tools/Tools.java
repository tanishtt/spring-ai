package org.example.tools;

import lombok.RequiredArgsConstructor;
import org.example.entity.HelpDeskTicket;
import org.example.model.TicketRequest;
import org.example.service.HelpDeskTicketService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Component
@RequiredArgsConstructor
public class Tools {
    private final Logger logger= LoggerFactory.getLogger(Tools.class);
    private final HelpDeskTicketService helpDeskTicketService;

    @Tool(name = "getCurrentDateTime", description = "Get the current date and time of the user's timezone")
    public String getCurrentDateTime() {
        logger.info("Calling getCurrentDateTime...");
        return LocalDateTime.now().toString();
    }

    @Tool(name = "getCurrentDateTimeByZone", description = "Get the current date and time in specified time zone")
    public String getCurrentDateTimeByZone(@ToolParam(required = true, description ="Value representing the time zone") String zone) {
        logger.info("Calling getCurrentDateTimeByZone...");
        return LocalDateTime.now(ZoneId.of(zone)).toString();
    }

    @Tool(name = "createTicket", description = "create the support ticket")
    public String createTicket(@ToolParam(required = true, description = "Details to create a support ticket")TicketRequest ticketRequest,
                        ToolContext toolContext){
        String username= (String) toolContext.getContext().get("username");
        logger.info("Creating ticket for user: "+username);
        HelpDeskTicket savedTicket= helpDeskTicketService.createTicket(ticketRequest, username);
        return "Ticket #"+savedTicket.getId()+" created successfully for user "+savedTicket;
    }

    @Tool(name = "closeTicket", description = "close the support ticket", returnDirect = false)
    public String closeTicket(@ToolParam(required = true, description = "Details to close a support ticket")Long id){
        logger.info("Closing ticket with ID: "+id);
        HelpDeskTicket savedTicket= helpDeskTicketService.closeTicket(id);
        return "Ticket #"+savedTicket.getId()+" closed successfully for user "+savedTicket;
    }

    @Tool(name = "getTicketsStatus", description = "fetch the status of tickets based on username")
    public List<HelpDeskTicket> getTicketsStatus(ToolContext toolContext){
        String username= (String) toolContext.getContext().get("username");
        logger.info("Fetching tickets for user: "+username);
        return helpDeskTicketService.getTicketsByUsername(username);
    }
}
