package com.xetsuke.ticketing.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Concert {
    private final UUID id = UUID.randomUUID();
    private final String title;
    private final String description;
    private final List<TicketType> ticketTypes;
    private boolean published = false;
    private final List<Ticket> issuedTickets = new ArrayList<>();

    public Concert(String title, String description, List<TicketType> ticketTypes){

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Concert title is required");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Concert description is required");
        }

        if (ticketTypes == null) {
            throw new IllegalArgumentException("Concert ticket types are required");
        }

        this.title = title;
        this.description = description;
        this.ticketTypes = new ArrayList<>(ticketTypes);
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public List<TicketType> getTicketTypes() {
        return List.copyOf(ticketTypes);
    }

    public void addTicketType(TicketType ticketType) {
        if (ticketType == null) {
            throw new IllegalArgumentException("Ticket type is required");
        }

        ticketTypes.add(ticketType);
    }

    public void publish() {
        if (ticketTypes.isEmpty()) {
            throw new IllegalStateException(
                    "A concert must have at least one ticket type before it can be published"
            );
        }

        published = true;
    }

    public boolean isPublished() {
        return published;
    }

    public Ticket issueTicket(String code, TicketType ticketType) {

        if (findIssuedTicket(code) != null) {
            throw new IllegalArgumentException("A ticket with this code already exists");
        }
        if (!isPublished()) {
            throw new IllegalStateException("The concert must be published before issuing tickets");
        }

        Ticket ticket = new Ticket(code, this, ticketType);

        int issuedForType = 0;
        for (Ticket issuedTicket : issuedTickets) {
            if (issuedTicket.getTicketType().equals(ticketType)) {
                issuedForType++;
            }
        }

        if (issuedForType >= ticketType.getCapacity()) {
            throw new IllegalStateException("This ticket type is sold out");
        }

        issuedTickets.add(ticket);
        return ticket;
    }

    private Ticket findIssuedTicket(String code) {
        for (Ticket ticket : issuedTickets) {
            if (ticket.getCode().equals(code)) {
                return ticket;
            }
        }

        return null;
    }

    public void checkInTicket(String code) {
        Ticket ticket = findIssuedTicket(code);

        if (ticket == null) {
            throw new IllegalArgumentException("Ticket code is not valid for this concert");
        }

        ticket.checkIn();
    }

    public UUID getId() {
        return id;
    }

}
